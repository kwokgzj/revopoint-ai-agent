package com.revopoint.ai.agent.bmsys.dify.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.exceptions.ExceptionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.revopoint.ai.agent.bmsys.agent.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.DifyAppBo;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.agent.mapper.DifyAppMapper;
import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.dify.domain.App;
import com.revopoint.ai.agent.bmsys.dify.domain.AppInfo;
import com.revopoint.ai.agent.bmsys.dify.service.DifyAppService;
import com.revopoint.ai.agent.bmsys.dify.service.DifyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 智能体APP管理Service业务层处理
 *
 * @author Jian Zhang
 * @date 2025-03-31
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class DifyAppServiceImpl implements DifyAppService {

    private final DifyAppMapper baseMapper;

    private final DifyService difyService;

    private final AppPrivilegeService privilegeService;

    /**
     * 查询智能体APP管理
     *
     * @param id 主键
     * @return 智能体APP管理
     */
    @Override
    public DifyAppVo queryById(Long id) {
        DifyAppVo difyAppVo = baseMapper.selectVoById(id);
        if (difyAppVo != null) {
            // 去查询智能体权限
            difyAppVo.setDepartmentPrivileges(privilegeService.queryDepartmentPriv(difyAppVo.getAppCode()));
            difyAppVo.setPersonalPrivileges(privilegeService.queryUserPriv(difyAppVo.getAppCode()));
        }
        return difyAppVo;
    }

    /**
     * 分页查询智能体APP管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 智能体APP管理分页列表
     */
    @Override
    public TableDataInfo<DifyAppVo> queryPageList(DifyAppBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DifyApp> lqw = buildQueryWrapper(bo);
        Page<DifyAppVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的智能体APP管理列表
     *
     * @param bo 查询条件
     * @return 智能体APP管理列表
     */
    @Override
    public List<DifyAppVo> queryList(DifyAppBo bo) {
        LambdaQueryWrapper<DifyApp> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DifyApp> buildQueryWrapper(DifyAppBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DifyApp> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getAppCode()), DifyApp::getAppCode, bo.getAppCode());
        lqw.eq(StringUtils.isNotBlank(bo.getWorkspace()), DifyApp::getWorkspace, bo.getWorkspace());
        lqw.like(StringUtils.isNotBlank(bo.getTitle()), DifyApp::getTitle, bo.getTitle());
        lqw.like(StringUtils.isNotBlank(bo.getDescription()), DifyApp::getDescription, bo.getDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), DifyApp::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增智能体APP管理
     *
     * @param bo 智能体APP管理
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(DifyAppBo bo) {
        DifyApp add = MapstructUtils.convert(bo, DifyApp.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改智能体APP管理
     *
     * @param bo 智能体APP管理
     * @return 是否修改成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByBo(DifyAppBo bo) {
        DifyApp update = MapstructUtils.convert(bo, DifyApp.class);
        validEntityBeforeSave(update);
        baseMapper.updateById(update);
        // 现在更新权限信息
        privilegeService.updatePrivileges(
                bo.getAppCode(),
                bo.getDepartmentPrivileges(),
                bo.getPersonalPrivileges(),
                AppPrivilegeService.APP_TYPE_DIFY
        );
        return true;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DifyApp entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除智能体APP管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 同步智能体列表
     *
     * @param workspace 工作空间ID
     */
    @Override
    @Transactional
    public void syncApp(String workspace) {
        log.info("开始同步工作空间[{}]的智能体列表", workspace);
        try {
            // 获取Dify平台的应用列表
            List<App> difyApps = difyService.getApps(workspace);
            if (difyApps == null || difyApps.isEmpty()) {
                log.info("工作空间[{}]无可用智能体", workspace);
                return;
            }
            log.info("从Dify平台获取到{}个智能体", difyApps.size());


            // 查询数据库中该工作空间下现有的应用
            LambdaQueryWrapper<DifyApp> queryWrapper = Wrappers.lambdaQuery();
            queryWrapper.eq(DifyApp::getWorkspace, workspace);
            List<DifyApp> dbApps = baseMapper.selectList(queryWrapper);
            Map<String, DifyApp> existingApps = dbApps.stream()
                    .collect(Collectors.toMap(DifyApp::getAppId, app -> app));

            // 收集Dify平台上的appId集合
            Set<String> difyAppIds = difyApps.stream()
                    .map(App::getId)
                    .collect(Collectors.toSet());

            // 删除在数据库中存在但在Dify平台上已不存在的应用
            List<Long> toDeleteIds = dbApps.stream()
                    .filter(dbApp -> !difyAppIds.contains(dbApp.getAppId()))
                    .map(DifyApp::getId)
                    .collect(Collectors.toList());

            List<String> toDeleteCodes = dbApps.stream()
                    .filter(dbApp -> !difyAppIds.contains(dbApp.getAppId()))
                    .map(DifyApp::getAppCode)
                    .collect(Collectors.toList());

            if (!toDeleteIds.isEmpty()) {
                log.info("删除已不存在的智能体, 数量: {}, ids: {}", toDeleteIds.size(), toDeleteIds);
                baseMapper.deleteBatchIds(toDeleteIds);
                // 删除权限
                privilegeService.deletePrivilegesByAppCode(toDeleteCodes);
            }

            // 如果dify平台没有应用，直接返回
            if (difyApps == null || difyApps.isEmpty()) {
                log.info("工作空间[{}]无可用智能体", workspace);
                return;
            }

            // 遍历Dify平台应用列表进行同步
            for (App difyApp : difyApps) {
                try {
                    syncSingleApp(difyApp, workspace, existingApps.get(difyApp.getId()));
                } catch (Exception e) {
                    log.error("同步智能体[{}]失败: {}", difyApp.getId(), e.getMessage());
                }
            }
            log.info("工作空间[{}]智能体同步完成", workspace);
        } catch (Exception e) {
            log.error("同步工作空间[{}]智能体列表失败: {}", workspace, ExceptionUtil.stacktraceToString(e));
            throw new ServiceException("同步智能体列表失败");
        }
    }

    /**
     * 获取启用的智能体
     *
     * @return
     */
    @Override
    public List<DifyAppVo> getEnableApps() {
        return baseMapper.selectVoList(
                new LambdaQueryWrapper<DifyApp>()
                        .eq(DifyApp::getStatus, "N")
        );
    }

    /**
     * 通过appcode查询智能体
     *
     * @param appCode 智能体编码
     * @return
     */
    @Override
    public DifyAppVo getByAppCode(String appCode) {
        return baseMapper.selectVoOne(
                new LambdaQueryWrapper<DifyApp>()
                        .eq(DifyApp::getAppCode, appCode)
                        .eq(DifyApp::getStatus, "N")
        );
    }

    /**
     * 批量授权智能体
     *
     * @param bo 批量授权信息
     * @return 是否成功
     */
    @Override
    public int batchAuth(BatchAuthBo bo) {
        if (bo.getAgentIds() == null || bo.getAgentIds().isEmpty()) {
            throw new ServiceException("请选择需要授权的智能体");
        }

        // 查询智能体信息
        List<DifyApp> apps = baseMapper.selectBatchIds(bo.getAgentIds());
        if (apps.isEmpty()) {
            throw new ServiceException("未找到指定的智能体");
        }

        // 批量更新权限
        for (DifyApp app : apps) {
            privilegeService.updatePrivileges(
                    app.getAppCode(),
                    bo.getDepartmentPrivileges(),
                    bo.getPersonalPrivileges(),
                    AppPrivilegeService.APP_TYPE_DIFY
            );
        }

        return 1;
    }

    /**
     * 同步单个智能体
     *
     * @param difyApp     从Dify平台获取的应用信息
     * @param workspace   工作空间ID
     * @param existingApp 数据库中已存在的应用信息(可能为null)
     */
    private void syncSingleApp(App difyApp, String workspace, DifyApp existingApp) {
        DifyApp app = new DifyApp();
        app.setAppId(difyApp.getId());
        app.setWorkspace(workspace);
        app.setTitle(difyApp.getName());
        app.setDescription(difyApp.getDescription());
        app.setMode(difyApp.getMode());
        app.setUpdatedTime(DateUtil.date(difyApp.getUpdatedAt() * 1000));
        app.setCreateTime(DateUtil.date(difyApp.getCreatedAt() * 1000));

        if (existingApp == null) {
            // 新增应用,需要查询详情获取app_code
            try {
                AppInfo appInfo = difyService.getAppInfo(difyApp.getId(), workspace);
                if (appInfo != null && appInfo.getSite() != null) {
                    if (Boolean.TRUE.equals(appInfo.getEnableSite())) {
                        app.setStatus("N"); // 正常状态
                    } else {
                        app.setStatus("D"); // 禁用状态
                    }
                    app.setAppCode(appInfo.getSite().getCode());
                }
            } catch (Exception e) {
                log.error("获取智能体[{}]详情失败: {}", difyApp.getId(), ExceptionUtil.stacktraceToString(e));
            }

            if (app.getAppCode() == null) {
                log.warn("智能体[{}]的app_code获取失败,将跳过同步", difyApp.getId());
                return;
            }

            log.info("新增智能体: {}", app);
            baseMapper.insert(app);
        } else {
            // 更新应用,保留原有的app_code和id
            app.setId(existingApp.getId());
            app.setTitle(difyApp.getName());
//            app.setStatus(existingApp.getStatus());
            log.info("更新智能体: {}", app);
            baseMapper.updateById(app);
        }
    }
}
