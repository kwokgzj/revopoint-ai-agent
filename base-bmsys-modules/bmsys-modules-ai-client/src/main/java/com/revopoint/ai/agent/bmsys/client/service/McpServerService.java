package com.revopoint.ai.agent.bmsys.client.service;

import com.revopoint.ai.agent.bmsys.client.domain.mcp.vo.MCPServerResp;
import com.revopoint.ai.agent.bmsys.client.domain.mcp.vo.McpServerVo;
import com.revopoint.ai.agent.bmsys.client.domain.mcp.bo.McpServerBo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * MCP ServerService接口
 *
 * @author Jian Zhang
 * @date 2025-07-07
 */
public interface McpServerService {

    /**
     * 查询MCP Server
     *
     * @param id 主键
     * @return MCP Server
     */
    McpServerVo queryById(Long id);

    /**
     * 分页查询MCP Server列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return MCP Server分页列表
     */
    TableDataInfo<McpServerVo> queryPageList(McpServerBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的MCP Server列表
     *
     * @param bo 查询条件
     * @return MCP Server列表
     */
    List<McpServerVo> queryList(McpServerBo bo);

    /**
     * 新增MCP Server
     *
     * @param bo MCP Server
     * @return 是否新增成功
     */
    Boolean insertByBo(McpServerBo bo);

    /**
     * 修改MCP Server
     *
     * @param bo MCP Server
     * @return 是否修改成功
     */
    Boolean updateByBo(McpServerBo bo);

    /**
     * 校验并批量删除MCP Server信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 客户端获取MCP Server列表
     *
     * @return
     */
    MCPServerResp getMcpServerList(Long userId);
}
