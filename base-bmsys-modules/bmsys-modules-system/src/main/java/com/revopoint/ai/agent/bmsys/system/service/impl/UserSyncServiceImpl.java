/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserSyncServiceImpl.java
 *   @brief
 *
 *   @author zhangjian
 *   @version
 *   @date 2025-03-27
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-27   |       | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.service.impl;

import cn.dev33.satoken.secure.BCrypt;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.dingtalk.api.response.OapiV2UserListResponse;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.system.dingtalk.domain.DingtalkUser;
import com.revopoint.ai.agent.bmsys.system.dingtalk.mapper.DingtalkUserMapper;
import com.revopoint.ai.agent.bmsys.system.dingtalk.service.DingtalkUserService;
import com.revopoint.ai.agent.bmsys.system.domain.SysUser;
import com.revopoint.ai.agent.bmsys.system.domain.SysUserRole;
import com.revopoint.ai.agent.bmsys.system.mapper.*;
import com.revopoint.ai.agent.bmsys.system.service.ISysConfigService;
import com.revopoint.ai.agent.bmsys.system.service.UserSyncService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author zhangjian
 * @date 2025/03/27 15:44
 **/
@Slf4j
@Service
@AllArgsConstructor
public class UserSyncServiceImpl implements UserSyncService {

    private final SysUserMapper sysUserMapper;
    private final SysDeptMapper deptMapper;
    private final SysRoleMapper roleMapper;
    private final SysPostMapper postMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final SysUserPostMapper userPostMapper;
    private final DingtalkUserService dingtalkUserService;
    private final DingtalkUserMapper dingtalkUserMapper;
    private final ISysConfigService sysConfigService;


    /**
     * 通过部门id从钉钉同步用户
     * 该方法会从钉钉API获取指定部门及其子部门的所有用户，然后将这些用户同步到系统中
     * 新用户会在系统中创建对应的sys_user和dingtalk_user记录，已有用户会更新其信息
     *
     * @param deptId 钉钉部门ID，用于指定从哪个部门开始同步用户
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void syncUserFromDingtalk(Long deptId) {
        log.info("开始从钉钉同步部门[{}]及其子部门的用户数据", deptId);

        // 1. 从钉钉获取指定部门及其子部门的所有用户
        List<OapiV2UserListResponse.ListUserResponse> dingUsers = dingtalkUserService.getAllUserInDept(deptId);
        if (CollUtil.isEmpty(dingUsers)) {
            log.info("钉钉部门[{}]及其子部门无用户数据，同步结束", deptId);
            return;
        }
        log.info("从钉钉获取到[{}]个用户数据", dingUsers.size());

        // 2. 提取所有钉钉用户的unionId
        List<String> unionIds = dingUsers.stream()
                .map(OapiV2UserListResponse.ListUserResponse::getUnionid)
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(unionIds)) {
            log.warn("获取到的钉钉用户中没有有效的unionId，同步终止");
            return;
        }

        // 3. 查询现有钉钉用户数据
        List<DingtalkUser> existDingUsers = dingtalkUserMapper.selectList(
                new LambdaQueryWrapper<DingtalkUser>()
                        .in(DingtalkUser::getUnionId, unionIds)
        );

        // 构建unionId到钉钉用户的映射
        Map<String, DingtalkUser> unionIdMap = existDingUsers.stream()
                .collect(Collectors.toMap(DingtalkUser::getUnionId, user -> user, (o1, o2) -> o1));

        // 4. 收集需要处理的系统用户ID
        Set<Long> sysUserIds = existDingUsers.stream()
                .map(DingtalkUser::getSysUserId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        // 5. 查询关联的系统用户数据
        Map<Long, SysUser> sysUserMap = new HashMap<>();
        if (CollUtil.isNotEmpty(sysUserIds)) {
            List<SysUser> sysUsers = sysUserMapper.selectUsersUserIdIn(sysUserIds);
            sysUserMap = sysUsers.stream()
                    .collect(Collectors.toMap(SysUser::getUserId, user -> user, (o1, o2) -> o1));
        }

        // 6. 处理每个钉钉用户
        List<DingtalkUser> dingUserToSave = new ArrayList<>();
        List<DingtalkUser> dingUserToUpdate = new ArrayList<>();
        List<SysUser> sysUserToSave = new ArrayList<>();
        List<SysUser> sysUserToUpdate = new ArrayList<>();
        List<SysUserRole> sysUserRolesToSave = new ArrayList<>();
        Long defaultRoleId = getDefaultRoleId();
        log.info("获取到的默认角色ID为[{}]", defaultRoleId);

        for (OapiV2UserListResponse.ListUserResponse dingUser : dingUsers) {
            processDingUser(dingUser, unionIdMap, sysUserMap,
                    dingUserToSave, dingUserToUpdate,
                    sysUserToSave, sysUserToUpdate);
        }

        // 7. 批量保存/更新数据
        if (CollUtil.isNotEmpty(sysUserToSave)) {
            log.info("新增系统用户[{}]条", sysUserToSave.size());
            sysUserMapper.insertBatch(sysUserToSave);
            // 这里组装需要保存的角色信息
            sysUserToSave.forEach(user -> sysUserRolesToSave.add(new SysUserRole(user.getUserId(), defaultRoleId)));
            userRoleMapper.insertBatch(sysUserRolesToSave);
            log.info("新增用户角色管理信息[{}]条", sysUserRolesToSave.size());
        }

        if (CollUtil.isNotEmpty(sysUserToUpdate)) {
            log.info("更新系统用户[{}]条", sysUserToUpdate.size());
            sysUserMapper.updateBatchById(sysUserToUpdate);
        }

        if (CollUtil.isNotEmpty(dingUserToSave)) {
            log.info("新增钉钉用户[{}]条", dingUserToSave.size());
            dingtalkUserMapper.insertBatch(dingUserToSave);
        }

        if (CollUtil.isNotEmpty(dingUserToUpdate)) {
            log.info("更新钉钉用户[{}]条", dingUserToUpdate.size());
            dingtalkUserMapper.updateBatchById(dingUserToUpdate);
        }


        // 8. 处理离职用户（针对全量同步）
        if (Objects.equals(deptId, NumberUtil.parseLong(sysConfigService.selectConfigByKey("sys.dept.rootId")))) {
            handleResignedUsers(unionIds);
        }

        log.info("钉钉用户同步完成，共处理[{}]个用户", dingUsers.size());
    }

    /**
     * 处理离职用户
     * 将不在本次同步列表中的钉钉用户标记为离职状态
     */
    private void handleResignedUsers(List<String> currentUnionIds) {
        log.info("开始处理离职用户...");

        // 查询所有钉钉类型的系统用户
        List<SysUser> allDingUsers = sysUserMapper.selectList(
                new LambdaQueryWrapper<SysUser>()
                        .eq(SysUser::getUserType, "dingtalk_user")
                        .eq(SysUser::getDelFlag, "0")
        );

        if (CollUtil.isEmpty(allDingUsers)) {
            log.info("系统中无钉钉用户，跳过离职处理");
            return;
        }

        // 查询这些用户对应的钉钉用户信息
        List<DingtalkUser> dingtalkUsers = dingtalkUserMapper.selectList(
                new LambdaQueryWrapper<DingtalkUser>()
                        .in(DingtalkUser::getSysUserId,
                                allDingUsers.stream().map(SysUser::getUserId).collect(Collectors.toList()))
        );

        // 找出需要禁用的用户（在系统中是钉钉用户但不在本次同步列表中）
        Set<String> currentUnionIdSet = new HashSet<>(currentUnionIds);
        Map<Long, DingtalkUser> sysUserIdToDingUserMap = dingtalkUsers.stream()
                .collect(Collectors.toMap(DingtalkUser::getSysUserId, d -> d, (o1, o2) -> o1));

        List<SysUser> usersToDisable = allDingUsers.stream()
                .filter(user -> {
                    DingtalkUser dingUser = sysUserIdToDingUserMap.get(user.getUserId());
                    return dingUser != null && !currentUnionIdSet.contains(dingUser.getUnionId());
                })
                .collect(Collectors.toList());

        // 批量更新离职用户状态
        if (CollUtil.isNotEmpty(usersToDisable)) {
            log.info("发现[{}]个离职用户，准备更新状态", usersToDisable.size());

            // 更新系统用户状态
            for (SysUser user : usersToDisable) {
                log.info("更新离职用户[{}({})]的状态", user.getNickName(), user.getUserName());
                user.setStatus("1"); // 设置为禁用状态
                user.setUpdateTime(new Date());
//                user.setUpdateBy(LoginHelper.getUserId());
                sysUserMapper.updateById(user);

                // 同时更新钉钉用户表状态
                DingtalkUser dingUser = sysUserIdToDingUserMap.get(user.getUserId());
                if (dingUser != null) {
                    dingtalkUserMapper.update(null,
                            new LambdaUpdateWrapper<DingtalkUser>()
                                    .set(DingtalkUser::getStatus, "D")
                                    .set(DingtalkUser::getUpdateTime, new Date())
                                    .eq(DingtalkUser::getSysUserId, user.getUserId()));
                }
            }
            log.info("已完成[{}]个离职用户状态更新", usersToDisable.size());
        } else {
            log.info("未发现需要处理的离职用户");
        }
    }

    private Long getDefaultRoleId() {
        String defaultRoleId = sysConfigService.selectConfigByKey("sys.user.defaultRoleId");
        if (StrUtil.isBlank(defaultRoleId)) {
            return null;
        }
        return NumberUtil.parseLong(defaultRoleId);
    }

    /**
     * 处理单个钉钉用户的同步
     * 该方法处理单个钉钉用户的同步逻辑，根据用户是否已存在于系统中决定是更新还是新增
     *
     * @param dingUser         从钉钉API获取的用户信息
     * @param unionIdMap       现有钉钉用户的unionId映射表，key为unionId，value为钉钉用户对象
     * @param sysUserMap       现有系统用户映射表，key为用户ID，value为系统用户对象
     * @param dingUserToSave   需要新增的钉钉用户列表，方法执行过程中会向该列表添加需要新增的用户
     * @param dingUserToUpdate 需要更新的钉钉用户列表，方法执行过程中会向该列表添加需要更新的用户
     * @param sysUserToSave    需要新增的系统用户列表，方法执行过程中会向该列表添加需要新增的用户
     * @param sysUserToUpdate  需要更新的系统用户列表，方法执行过程中会向该列表添加需要更新的用户
     */
    private void processDingUser(OapiV2UserListResponse.ListUserResponse dingUser,
                                 Map<String, DingtalkUser> unionIdMap,
                                 Map<Long, SysUser> sysUserMap,
                                 List<DingtalkUser> dingUserToSave,
                                 List<DingtalkUser> dingUserToUpdate,
                                 List<SysUser> sysUserToSave,
                                 List<SysUser> sysUserToUpdate) {
        String unionId = dingUser.getUnionid();
        log.info("处理钉钉用户[{}]，unionId: {}", dingUser.getName(), unionId);

        // 如果unionId为空，则跳过处理
        if (StrUtil.isBlank(unionId)) {
            log.warn("钉钉用户[{}]的unionId为空，跳过处理", dingUser.getName());
            return;
        }

        // 通过unionId查找已存在的记录
        DingtalkUser existUser = unionIdMap.get(unionId);

        if (existUser != null) {
            // 更新已存在的钉钉用户
            updateExistDingUser(dingUser, existUser, sysUserMap, dingUserToUpdate, sysUserToUpdate);
        } else {
            // 创建新钉钉用户和系统用户
            createNewUser(dingUser, dingUserToSave, sysUserToSave);
        }
    }

    /**
     * 更新已存在的钉钉用户
     * 该方法处理已存在钉钉用户的更新逻辑，包括钉钉用户信息和系统用户信息的更新
     * 只有在数据有变化时才会添加到更新列表中
     *
     * @param dingUser         从钉钉API获取的用户信息
     * @param existUser        数据库中已存在的钉钉用户信息
     * @param sysUserMap       系统用户映射表，key为用户ID，value为系统用户对象
     * @param dingUserToUpdate 需要更新的钉钉用户列表，有变更时会将用户添加到此列表
     * @param sysUserToUpdate  需要更新的系统用户列表，有变更时会将用户添加到此列表
     */
    private void updateExistDingUser(OapiV2UserListResponse.ListUserResponse dingUser,
                                     DingtalkUser existUser,
                                     Map<Long, SysUser> sysUserMap,
                                     List<DingtalkUser> dingUserToUpdate,
                                     List<SysUser> sysUserToUpdate) {
        // 更新钉钉用户信息
        boolean needUpdateDingUser = false;

        // 更新名称
        if (!StrUtil.equals(existUser.getName(), dingUser.getName())) {
            existUser.setName(dingUser.getName());
            needUpdateDingUser = true;
        }

        // 更新工号
        if (!StrUtil.equals(existUser.getJobNumber(), dingUser.getJobNumber())) {
            existUser.setJobNumber(dingUser.getJobNumber());
            needUpdateDingUser = true;
        }

        // 更新手机号
        if (!StrUtil.equals(existUser.getMobile(), dingUser.getMobile())) {
            existUser.setMobile(dingUser.getMobile());
            needUpdateDingUser = true;
        }

        // 更新钉钉用户ID
        if (!StrUtil.equals(existUser.getDingtalkUserId(), dingUser.getUserid())) {
            existUser.setDingtalkUserId(dingUser.getUserid());
            needUpdateDingUser = true;
        }

        // 根据钉钉用户的激活状态更新状态
        String newStatus = dingUser.getActive() ? "N" : "D";
        if (!StrUtil.equals(existUser.getStatus(), newStatus)) {
            existUser.setStatus(newStatus);
            needUpdateDingUser = true;
        }

        if (needUpdateDingUser) {
            existUser.setUpdateTime(new Date());
            dingUserToUpdate.add(existUser);
        }

        // 更新关联的系统用户
        Long sysUserId = existUser.getSysUserId();
        if (sysUserId != null) {
            SysUser sysUser = sysUserMap.get(sysUserId);
            if (sysUser != null) {
                boolean needUpdateSysUser = false;

                // 更新系统用户名称
                if (!StrUtil.equals(sysUser.getNickName(), dingUser.getName())) {
                    sysUser.setNickName(dingUser.getName());
                    needUpdateSysUser = true;
                }

                // 更新手机号
                if (!StrUtil.equals(sysUser.getPhonenumber(), dingUser.getMobile())) {
                    sysUser.setPhonenumber(dingUser.getMobile());
                    needUpdateSysUser = true;
                }

                // 更新部门信息
                String deptIds = convertDeptIdListToString(dingUser.getDeptIdList());
                if (!StrUtil.equals(sysUser.getDeptId(), deptIds)) {
                    sysUser.setDeptId(deptIds);
                    needUpdateSysUser = true;
                }

                // 更新头像
                if (!StrUtil.equals(sysUser.getAvatar(), dingUser.getAvatar())) {
                    sysUser.setAvatar(dingUser.getAvatar());
                    needUpdateSysUser = true;
                }

                // 根据钉钉用户的激活状态更新系统用户状态
                String newSysStatus = dingUser.getActive() ? "0" : "1";
                if (!StrUtil.equals(sysUser.getStatus(), newSysStatus)) {
                    sysUser.setStatus(newSysStatus);
                    needUpdateSysUser = true;
                }

                // 把删除状态更正回来
                if (!StrUtil.equals(sysUser.getDelFlag(), "0")) {
                    sysUser.setDelFlag("0");
                    needUpdateSysUser = true;
                }

                if (needUpdateSysUser) {
                    sysUser.setUpdateTime(new Date());
                    sysUser.setUpdateBy(LoginHelper.getUserId());
                    sysUserToUpdate.add(sysUser);
                }
            }
        }
    }

    /**
     * 创建新用户
     * 该方法创建新的系统用户和钉钉用户记录
     *
     * @param dingUser       从钉钉API获取的用户信息
     * @param dingUserToSave 需要保存的钉钉用户列表，新创建的钉钉用户会添加到此列表
     * @param sysUserToSave  需要保存的系统用户列表，新创建的系统用户会添加到此列表
     */
    private void createNewUser(OapiV2UserListResponse.ListUserResponse dingUser,
                               List<DingtalkUser> dingUserToSave,
                               List<SysUser> sysUserToSave) {
        // 创建系统用户
        SysUser sysUser = new SysUser();
        sysUser.setUserId(snowflakeIdGenerator());
        sysUser.setUserName(generateUserName(dingUser));
        sysUser.setNickName(dingUser.getName());
        sysUser.setAvatar(dingUser.getAvatar());
        sysUser.setUserType("dingtalk_user");
        sysUser.setDeptId(convertDeptIdListToString(dingUser.getDeptIdList()));
        sysUser.setPhonenumber(dingUser.getMobile());
        sysUser.setStatus(dingUser.getActive() ? "0" : "1");
        sysUser.setDelFlag("0");
        sysUser.setCreateTime(new Date());
        sysUser.setUpdateTime(new Date());
        sysUser.setCreateBy(LoginHelper.getUserId());
        sysUser.setUpdateBy(LoginHelper.getUserId());

        // 设置默认密码
        String initPassword = sysConfigService.selectConfigByKey("sys.user.initPassword");
        if ("__RANDOM__]".equals(initPassword)) {
            log.info("使用随机生成的密码");
            initPassword = IdUtil.simpleUUID().substring(0, 16); // 生成16位随机密码
        }
        sysUser.setPassword(BCrypt.hashpw(initPassword)); // 加密后的默认密码

        // 创建钉钉用户
        DingtalkUser dingUserEntity = new DingtalkUser();
        dingUserEntity.setId(snowflakeIdGenerator());
        dingUserEntity.setName(dingUser.getName());
        dingUserEntity.setUnionId(dingUser.getUnionid());
        dingUserEntity.setSysUserId(sysUser.getUserId());
        dingUserEntity.setDingtalkUserId(dingUser.getUserid());
        dingUserEntity.setJobNumber(dingUser.getJobNumber());
        dingUserEntity.setMobile(dingUser.getMobile());
        dingUserEntity.setStatus(dingUser.getActive() ? "N" : "D");
        dingUserEntity.setCreateTime(new Date());
        dingUserEntity.setUpdateTime(new Date());

        sysUserToSave.add(sysUser);
        dingUserToSave.add(dingUserEntity);
    }

    /**
     * 生成用户ID
     * 使用简化版的雪花算法生成唯一ID
     *
     * @return 生成的唯一ID
     */
    private Long snowflakeIdGenerator() {
        return IdUtil.getSnowflakeNextId();
    }

    /**
     * 根据钉钉用户信息生成系统用户名
     * 按优先级依次尝试：工号 -> 手机号 -> 邮箱 -> 用户ID -> 随机生成
     */
    private String generateUserName(OapiV2UserListResponse.ListUserResponse dingUser) {
        return Stream.of(
                        dingUser.getJobNumber(),
                        dingUser.getMobile(),
                        dingUser.getEmail(),
                        dingUser.getUserid()
                )
                .filter(StrUtil::isNotBlank)
                .findFirst()
                .orElseGet(this::generateFallbackUserName);
    }

    private String generateFallbackUserName() {
        // 按当前时间生成一个随机用户名（250715_4位随机数）
        return StrUtil.format("d{}{}", DateUtil.format(new Date(), "yyMMdd"), RandomUtil.randomNumbers(4));
    }


    /**
     * 将部门ID列表转换为逗号分隔的字符串
     *
     * @param deptIdList 部门ID列表
     * @return 逗号分隔的部门ID字符串，如果列表为空则返回空字符串
     */
    private String convertDeptIdListToString(List<Long> deptIdList) {
        if (CollUtil.isEmpty(deptIdList)) {
            return "";
        }
        return deptIdList.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }
}
