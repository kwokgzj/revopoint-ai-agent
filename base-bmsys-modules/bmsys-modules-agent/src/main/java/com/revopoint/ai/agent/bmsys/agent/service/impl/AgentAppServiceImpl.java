package com.revopoint.ai.agent.bmsys.agent.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.revopoint.ai.agent.bmsys.agent.domain.AgentApp;
import com.revopoint.ai.agent.bmsys.agent.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.AgentAppBo;
import com.revopoint.ai.agent.bmsys.agent.domain.bo.BatchAuthBo;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppBriefVo;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppVo;
import com.revopoint.ai.agent.bmsys.agent.mapper.AgentAppMapper;
import com.revopoint.ai.agent.bmsys.agent.service.AgentAppService;
import com.revopoint.ai.agent.bmsys.agent.service.AppPrivilegeService;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.system.util.jwt.JwtHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 通用智能体APPService业务层处理
 *
 * @author Jian Zhang
 * @date 2025-05-07
 */
@RequiredArgsConstructor
@Service
public class AgentAppServiceImpl implements AgentAppService {

    private final AgentAppMapper baseMapper;
    private final AppPrivilegeService privilegeService;

    /**
     * 查询通用智能体APP
     *
     * @param id 主键
     * @return 通用智能体APP
     */
    @Override
    public AgentAppVo queryById(Long id) {
        AgentAppVo agentAppVo = baseMapper.selectVoById(id);
        // 包含权限
        if (agentAppVo != null) {
            // 去查询智能体权限
            agentAppVo.setDepartmentPrivileges(privilegeService.queryDepartmentPriv(agentAppVo.getAppId()));
            agentAppVo.setPersonalPrivileges(privilegeService.queryUserPriv(agentAppVo.getAppId()));
        }
        return agentAppVo;
    }

    /**
     * 分页查询通用智能体APP列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 通用智能体APP分页列表
     */
    @Override
    public TableDataInfo<AgentAppVo> queryPageList(AgentAppBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<AgentApp> lqw = buildQueryWrapper(bo);
        Page<AgentAppVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的通用智能体APP列表
     *
     * @param bo 查询条件
     * @return 通用智能体APP列表
     */
    @Override
    public List<AgentAppVo> queryList(AgentAppBo bo) {
        LambdaQueryWrapper<AgentApp> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<AgentApp> buildQueryWrapper(AgentAppBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<AgentApp> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getAppId()), AgentApp::getAppId, bo.getAppId());
        lqw.like(StringUtils.isNotBlank(bo.getAppSecret()), AgentApp::getAppSecret, bo.getAppSecret());
        lqw.like(StringUtils.isNotBlank(bo.getAppJwtPubKey()), AgentApp::getAppJwtPubKey, bo.getAppJwtPubKey());
        lqw.like(StringUtils.isNotBlank(bo.getAppJwtPrivKey()), AgentApp::getAppJwtPrivKey, bo.getAppJwtPrivKey());
        lqw.like(StringUtils.isNotBlank(bo.getTitle()), AgentApp::getTitle, bo.getTitle());
        lqw.like(StringUtils.isNotBlank(bo.getDescription()), AgentApp::getDescription, bo.getDescription());
        lqw.like(StringUtils.isNotBlank(bo.getUrl()), AgentApp::getUrl, bo.getUrl());
        lqw.like(StringUtils.isNotBlank(bo.getType()), AgentApp::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getLogo()), AgentApp::getLogo, bo.getLogo());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), AgentApp::getStatus, bo.getStatus());
        lqw.like(StringUtils.isNotBlank(bo.getTokenParamKey()), AgentApp::getTokenParamKey, bo.getTokenParamKey());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
                AgentApp::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));
        return lqw;
    }

    /**
     * 新增通用智能体APP
     *
     * @param bo 通用智能体APP
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(AgentAppBo bo) {
        AgentApp add = MapstructUtils.convert(bo, AgentApp.class);
        validEntityBeforeSave(add);
        // 生成appid和密钥对
        String appId = "AG-" + IdUtil.getSnowflakeNextIdStr();
        String appSecret = IdUtil.fastUUID();
        Map<String, String> keyPair = JwtHelper.generateKeyPair();
        add.setAppId(appId);
        add.setAppSecret(appSecret);
        add.setAppJwtPubKey(keyPair.get("publicKey"));
        add.setAppJwtPrivKey(keyPair.get("privateKey"));
        add.setCreateTime(new java.util.Date());
        add.setCreateBy(LoginHelper.getUserId());
        if (StringUtils.isEmpty(add.getTokenParamKey())) {
            add.setTokenParamKey("client_token");
        }
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改通用智能体APP
     *
     * @param bo 通用智能体APP
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(AgentAppBo bo) {
        AgentApp update = MapstructUtils.convert(bo, AgentApp.class);
        validEntityBeforeSave(update);
        if (StringUtils.isEmpty(update.getTokenParamKey())) {
            update.setTokenParamKey("client_token");
        }
        // 处理权限
        privilegeService.updatePrivileges(
                bo.getAppId(),
                bo.getDepartmentPrivileges(),
                bo.getPersonalPrivileges(),
                AppPrivilegeService.APP_TYPE_AGENT
        );
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(AgentApp entity) {
        if (entity == null) {
            throw new RuntimeException("实体不能为空");
        }
    }

    /**
     * 校验并批量删除通用智能体APP信息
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
     * 获取启用的智能体
     *
     * @return
     */
    @Override
    public List<AgentAppBriefVo> getEnableApps() {
        List<AgentAppVo> agentAppVos = baseMapper.selectVoList(
                new LambdaQueryWrapper<AgentApp>()
                        .eq(AgentApp::getStatus, "N")
        );
        ArrayList<AgentAppBriefVo> result = new ArrayList<>();
        if (agentAppVos.isEmpty()) {
            return result;
        }
        agentAppVos.forEach((app) -> {
            AgentAppBriefVo vo = new AgentAppBriefVo();
            BeanUtil.copyProperties(app, vo);
            result.add(vo);
        });

        return result;
    }

    @Override
    public int batchAuth(BatchAuthBo bo) {
        if (bo.getAgentIds() == null || bo.getAgentIds().isEmpty()) {
            throw new ServiceException("请选择需要授权的智能体");
        }

        // 查询智能体信息
        List<AgentApp> apps = baseMapper.selectBatchIds(bo.getAgentIds());
        if (apps.isEmpty()) {
            throw new ServiceException("未找到指定的智能体");
        }

        // 批量更新权限
        for (AgentApp app : apps) {
            privilegeService.updatePrivileges(
                    app.getAppId(),
                    bo.getDepartmentPrivileges(),
                    bo.getPersonalPrivileges(),
                    AppPrivilegeService.APP_TYPE_AGENT
            );
        }

        return 1;
    }
}
