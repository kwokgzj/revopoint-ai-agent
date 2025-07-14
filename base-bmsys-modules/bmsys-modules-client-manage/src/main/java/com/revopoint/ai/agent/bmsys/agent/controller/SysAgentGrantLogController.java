package com.revopoint.ai.agent.bmsys.agent.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.SysAgentGrantLogVo;
import com.revopoint.ai.agent.bmsys.agent.service.SysAgentGrantLogService;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.web.core.BaseController;
import com.revopoint.ai.agent.bmsys.system.domain.bo.SysOperLogBo;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 智能体授权操作日志记录
 *
 * @author Jian Zhang
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/monitor/agent-grant-log")
public class SysAgentGrantLogController extends BaseController {

    private final SysAgentGrantLogService operLogService;

    /**
     * 获取操作日志记录列表
     */
    @SaCheckPermission("monitor:agentgrantlog:list")
    @GetMapping("/list")
    public TableDataInfo<SysAgentGrantLogVo> list(SysOperLogBo operLog, PageQuery pageQuery) {
        return operLogService.selectPageAgentGrantLogList(operLog, pageQuery);
    }
}
