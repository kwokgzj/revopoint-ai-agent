package com.revopoint.ai.agent.bmsys.agent.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.ai.agent.bmsys.common.excel.annotation.ExcelDictFormat;
import com.revopoint.ai.agent.bmsys.common.excel.convert.ExcelDictConvert;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 智能体授权视图
 *
 * @author Jian Zhang
 * @date 2023-02-07
 */
@Data
@ExcelIgnoreUnannotated
public class SysAgentGrantLogVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 日志主键
     */
    @ExcelProperty(value = "日志主键")
    private Long operId;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 操作
     */
    private String title;

    /**
     * 智能体名称
     */
    @ExcelProperty(value = "智能体名称")
    private String agentTitle;

    /**
     * 部门权限
     */
    @ExcelProperty(value = "部门权限")
    private String departmentPrivilege;

    /**
     * 个人权限
     */
    @ExcelProperty(value = "个人权限")
    private String personPrivilege;


    /**
     * 方法名称
     */
    @ExcelProperty(value = "请求方法")
    private String method;

    /**
     * 请求方式
     */
    @ExcelProperty(value = "请求方式")
    private String requestMethod;


    /**
     * 操作人员
     */
    @ExcelProperty(value = "操作人员")
    private String operName;


    /**
     * 请求URL
     */
    @ExcelProperty(value = "请求地址")
    private String operUrl;

    /**
     * 主机地址
     */
    @ExcelProperty(value = "操作地址")
    private String operIp;

    /**
     * 操作地点
     */
    @ExcelProperty(value = "操作地点")
    private String operLocation;

    /**
     * 请求参数
     */
    @ExcelProperty(value = "请求参数")
    private String operParam;

    /**
     * 返回参数
     */
    @ExcelProperty(value = "返回参数")
    private String jsonResult;

    /**
     * 操作状态（0正常 1异常）
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "sys_common_status")
    private Integer status;

    /**
     * 错误消息
     */
    @ExcelProperty(value = "错误消息")
    private String errorMsg;

    /**
     * 操作时间
     */
    @ExcelProperty(value = "操作时间")
    private Date operTime;

    /**
     * 消耗时间
     */
    @ExcelProperty(value = "消耗时间")
    private Long costTime;
}
