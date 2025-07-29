package com.revopoint.ai.agent.bmsys.mcp.service.impl;

import com.revopoint.ai.agent.bmsys.mcp.domain.vo.MCPServerResp;
import com.revopoint.ai.agent.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.revopoint.ai.agent.bmsys.agent.utils.AppPrivilegeUtils;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.mcp.service.McpAuthService;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysUserVo;
import com.revopoint.ai.agent.bmsys.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.revopoint.ai.agent.bmsys.mcp.domain.bo.McpServerBo;
import com.revopoint.ai.agent.bmsys.mcp.domain.vo.McpServerVo;
import com.revopoint.ai.agent.bmsys.mcp.domain.McpServer;
import com.revopoint.ai.agent.bmsys.mcp.mapper.McpServerMapper;
import com.revopoint.ai.agent.bmsys.mcp.service.McpServerService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * MCP ServerService业务层处理
 *
 * @author Jian Zhang
 * @date 2025-07-07
 */
@RequiredArgsConstructor
@Service
public class McpServerServiceImpl implements McpServerService {

    private final McpServerMapper baseMapper;

    private final McpAuthService mcpAuthService;
    private final AppPrivilegeUtils appPrivilegeUtils;
    private final ISysUserService sysUserService;

    /**
     * 查询MCP Server
     *
     * @param id 主键
     * @return MCP Server
     */
    @Override
    public McpServerVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询MCP Server列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return MCP Server分页列表
     */
    @Override
    public TableDataInfo<McpServerVo> queryPageList(McpServerBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<McpServer> lqw = buildQueryWrapper(bo);
        Page<McpServerVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的MCP Server列表
     *
     * @param bo 查询条件
     * @return MCP Server列表
     */
    @Override
    public List<McpServerVo> queryList(McpServerBo bo) {
        LambdaQueryWrapper<McpServer> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<McpServer> buildQueryWrapper(McpServerBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<McpServer> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getId() != null, McpServer::getId, bo.getId());
        lqw.like(StringUtils.isNotBlank(bo.getName()), McpServer::getName, bo.getName());
        lqw.like(StringUtils.isNotBlank(bo.getDisplayName()), McpServer::getDisplayName, bo.getDisplayName());
        lqw.eq(StringUtils.isNotBlank(bo.getIcon()), McpServer::getIcon, bo.getIcon());
        lqw.like(StringUtils.isNotBlank(bo.getDescription()), McpServer::getDescription, bo.getDescription());
        lqw.like(StringUtils.isNotBlank(bo.getLongDescription()), McpServer::getLongDescription,
                bo.getLongDescription());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), McpServer::getType, bo.getType());
        lqw.eq(StringUtils.isNotBlank(bo.getCommand()), McpServer::getCommand, bo.getCommand());
        lqw.like(StringUtils.isNotBlank(bo.getPackageName()), McpServer::getPackageName, bo.getPackageName());
        lqw.eq(StringUtils.isNotBlank(bo.getPackageUrl()), McpServer::getPackageUrl, bo.getPackageUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getCommandArgs()), McpServer::getCommandArgs, bo.getCommandArgs());
        lqw.eq(StringUtils.isNotBlank(bo.getBaseUrl()), McpServer::getBaseUrl, bo.getBaseUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getVersion()), McpServer::getVersion, bo.getVersion());
        lqw.eq(StringUtils.isNotBlank(bo.getPlatformOs()), McpServer::getPlatformOs, bo.getPlatformOs());
        lqw.eq(StringUtils.isNotBlank(bo.getPlatformArch()), McpServer::getPlatformArch, bo.getPlatformArch());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), McpServer::getStatus, bo.getStatus());
        lqw.eq(bo.getCreateTime() != null, McpServer::getCreateTime, bo.getCreateTime());
        lqw.eq(bo.getUpdateTime() != null, McpServer::getUpdateTime, bo.getUpdateTime());
        return lqw;
    }

    /**
     * 新增MCP Server
     *
     * @param bo MCP Server
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(McpServerBo bo) {
        McpServer add = MapstructUtils.convert(bo, McpServer.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改MCP Server
     *
     * @param bo MCP Server
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(McpServerBo bo) {
        McpServer update = MapstructUtils.convert(bo, McpServer.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(McpServer entity) {
        // TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除MCP Server信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 客户端获取MCP Server列表（基于用户权限过滤）
     *
     * @return
     */
    @Override
    public MCPServerResp getMcpServerList(Long userId) {
        // 获取所有启用的MCP Server
        Collection<McpServer> allMcpServers = baseMapper.selectList(
                new LambdaQueryWrapper<McpServer>()
                        .eq(McpServer::getStatus, "N") // 仅查询状态为N的服务器
                        .orderByAsc(McpServer::getCreateTime) // 按创建时间升序排序
        );

        // 如果是超级管理员，返回所有服务器
        if (LoginHelper.isSuperAdmin(userId)) {
            return buildMcpServerResp(userId, allMcpServers);
        }

        // 获取用户信息
        SysUserVo userVo = sysUserService.selectUserById(userId);
        if (userVo == null) {
            return buildEmptyMcpServerResp(userId);
        }

        // 根据权限过滤MCP Server
        List<McpServer> authorizedServers = allMcpServers.stream()
                .filter(mcpServer -> {
                    // 使用id作为应用编码检查权限
                    String appCode = String.valueOf(mcpServer.getId());
                    return appPrivilegeUtils.checkUserPrivilege(userId, userVo.getDeptId(), appCode);
                })
                .collect(Collectors.toList());

        return buildMcpServerResp(userId, authorizedServers);
    }

    /**
     * 构建MCP Server响应对象
     */
    private MCPServerResp buildMcpServerResp(Long userId, Collection<McpServer> mcpServers) {
        // 生成JWT令牌，包含用户可访问的服务器名称
        String token = mcpAuthService.generateMcpToken(userId + "",
                mcpServers.stream().map(McpServer::getName).collect(Collectors.toList()));

        MCPServerResp mcpServerResp = new MCPServerResp();
        mcpServerResp.setMcpToken(token);

        if (mcpServers.isEmpty()) {
            return mcpServerResp;
        }

        ArrayList<MCPServerResp.MCPServerItem> serverItems = new ArrayList<>();
        // 将查询结果转换为响应对象
        for (McpServer mcpServer : mcpServers) {
            MCPServerResp.MCPServerItem item = new MCPServerResp.MCPServerItem();
            item.setBaseUrl(mcpServer.getBaseUrl());
            item.setDescription(mcpServer.getDescription());
            item.setDisplayName(mcpServer.getDisplayName());
            item.setIcon(mcpServer.getIcon());
            item.setLongDescription(mcpServer.getLongDescription());
            item.setName(mcpServer.getName());
            item.setPackageUrl(mcpServer.getPackageUrl());
            item.setPlatformArch(mcpServer.getPlatformArch());
            item.setPlatformos(mcpServer.getPlatformOs());
            item.setType(mcpServer.getType());
            item.setVersion(mcpServer.getVersion());
            serverItems.add(item);
        }

        mcpServerResp.setServers(serverItems);
        return mcpServerResp;
    }

    /**
     * 构建空的MCP Server响应对象
     */
    private MCPServerResp buildEmptyMcpServerResp(Long userId) {
        MCPServerResp mcpServerResp = new MCPServerResp();
        mcpServerResp.setMcpToken(mcpAuthService.generateMcpToken(userId + "", new ArrayList<>()));
        mcpServerResp.setServers(new ArrayList<>());
        return mcpServerResp;
    }
}
