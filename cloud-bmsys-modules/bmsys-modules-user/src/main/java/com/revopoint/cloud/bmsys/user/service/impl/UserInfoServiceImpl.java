package com.revopoint.cloud.bmsys.user.service.impl;

import java.util.Date;

import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.extra.servlet.ServletUtil;
import cn.hutool.http.server.HttpServerRequest;
import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import com.revopoint.cloud.bmsys.common.core.domain.model.LoginUser;
import com.revopoint.cloud.bmsys.common.core.service.AreaNameService;
import com.revopoint.cloud.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.cloud.bmsys.common.core.utils.ServletUtils;
import com.revopoint.cloud.bmsys.common.core.utils.StringUtils;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.revopoint.cloud.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.cloud.bmsys.user.domain.UserActivityLog;
import com.revopoint.cloud.bmsys.user.enums.UserActiveEnum;
import com.revopoint.cloud.bmsys.user.mapper.UserActivityLogMapper;
import com.revopoint.cloud.bmsys.user.service.IUserActivityLogService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.revopoint.cloud.bmsys.user.domain.bo.UserInfoBo;
import com.revopoint.cloud.bmsys.user.domain.vo.UserInfoVo;
import com.revopoint.cloud.bmsys.user.domain.UserInfo;
import com.revopoint.cloud.bmsys.user.mapper.UserInfoMapper;
import com.revopoint.cloud.bmsys.user.service.IUserInfoService;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 用户信息Service业务层处理
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UserInfoServiceImpl implements IUserInfoService {

    private final UserInfoMapper baseMapper;

    private final AreaNameService areaNameService;

    private final HttpServletRequest httpServletRequest;

    private final UserActivityLogMapper userActivityLogMapper;

    /**
     * 查询用户信息
     *
     * @param id 主键
     * @return 用户信息
     */
    @Override
    public UserInfoVo queryById(String id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询用户信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户信息分页列表
     */
    @Override
    public TableDataInfo<UserInfoVo> queryPageList(UserInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UserInfo> lqw = buildQueryWrapper(bo);
        Page<UserInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        // 处理地区名称
        for (UserInfoVo record : result.getRecords()) {
            record.setAreaName(areaNameService.getAreaName(record.getAreaCode()));
        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户信息列表
     *
     * @param bo 查询条件
     * @return 用户信息列表
     */
    @Override
    public List<UserInfoVo> queryList(UserInfoBo bo) {
        LambdaQueryWrapper<UserInfo> lqw = buildQueryWrapper(bo);
        List<UserInfoVo> userInfoVos = baseMapper.selectVoList(lqw);
        for (UserInfoVo infoVo : userInfoVos) {
            infoVo.setAreaName(areaNameService.getAreaName(infoVo.getAreaCode()));
        }
        return userInfoVos;
    }

    private LambdaQueryWrapper<UserInfo> buildQueryWrapper(UserInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UserInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getId()), UserInfo::getId, bo.getId());
        lqw.like(StringUtils.isNotBlank(bo.getUserId()), UserInfo::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getEmail()), UserInfo::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), UserInfo::getAreaCode, bo.getAreaCode());
        lqw.eq(StringUtils.isNotBlank(bo.getUserStatus()), UserInfo::getUserStatus, bo.getUserStatus());
        lqw.between(params.get("beginRegisterTime") != null && params.get("endRegisterTime") != null,
                UserInfo::getRegisterTime, params.get("beginRegisterTime"), params.get("endRegisterTime"));
        lqw.eq(StringUtils.isNotBlank(bo.getDzone()), UserInfo::getDzone, bo.getDzone());
        lqw.orderByDesc(UserInfo::getRegisterTime);
        return lqw;
    }

    /**
     * 新增用户信息
     *
     * @param bo 用户信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UserInfoBo bo) {
        UserInfo add = MapstructUtils.convert(bo, UserInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改用户信息
     *
     * @param bo 用户信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UserInfoBo bo) {
        UserInfo update = MapstructUtils.convert(bo, UserInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UserInfo entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    @Transactional
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        log.info("删除用户信息，ids:{},是否校验:{}", ids, isValid);
        ArrayList<UserInfo> deleteUserInfoList = new ArrayList<>();
        // 查看用户是否存在
        for (String id : ids) {
            UserInfo userInfo = baseMapper.selectById(id);
            if (userInfo == null) {
                log.info("用户信息不存在，id:{}", id);
                return false;
            }
            deleteUserInfoList.add(userInfo);
        }

        ArrayList<UserActivityLog> logList = new ArrayList<>();
        for (UserInfo userInfo : deleteUserInfoList) {
            // 写用户注销日志
            UserActivityLog userActivityLog = new UserActivityLog();
            userActivityLog.setUid(NumberUtil.parseLong(userInfo.getId()));
            userActivityLog.setActType(UserActiveEnum.UN_REGISTER.getActType());
            String logStr = String.format("[管理员操作]注销账户, UID:%s, UNAME:%s, EMAIL:%s, 操作员：%s",
                    userInfo.getId(), userInfo.getUserId(), userInfo.getEmail(), LoginHelper.getLoginUser().getUsername());
            log.info("用户注销账户, {}", logStr);
            userActivityLog.setActDesc(logStr);
            userActivityLog.setIp(ServletUtils.getClientIP(httpServletRequest));
            userActivityLog.setIpArea("后台管理系统");
            final UserAgent userAgent = UserAgentUtil.parse(httpServletRequest.getHeader("User-Agent"));
            userActivityLog.setOsType(userAgent.getOs().getName());
            userActivityLog.setOsVersion(userAgent.getOsVersion());
            userActivityLog.setSoftware("Admin Web");
            userActivityLog.setSoftwareVersion("1.0.0");
            userActivityLog.setDzone(userInfo.getDzone());
            userActivityLog.setCreateTime(new Date());
            logList.add(userActivityLog);
        }
        // 插入日志
        userActivityLogMapper.insertBatch(logList);
        log.info("批量插入注销日志成功！");
        // 删除用户
        baseMapper.deleteBatchIds(deleteUserInfoList.stream().map(UserInfo::getId).collect(Collectors.toSet()));
        log.info("批量删除用户信息成功！");

        return true;
    }
}
