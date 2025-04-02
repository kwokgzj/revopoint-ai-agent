package com.revopoint.ai.agent.bmsys.system.domain.vo;

import java.util.Collection;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.system.domain.DifyApp;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.ai.agent.bmsys.common.excel.annotation.ExcelDictFormat;
import com.revopoint.ai.agent.bmsys.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


/**
 * 智能体APP管理视图对象 dify_app
 *
 * @author Jian Zhang
 * @date 2025-03-31
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DifyApp.class)
public class DifyAppVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 智能体ID
     */
    @ExcelProperty(value = "智能体ID")
    private String appId;


    /**
     * 聊天页面Code
     */
    @ExcelProperty(value = "聊天页面Code")
    private String appCode;

    /**
     * 智能体名称
     */
    @ExcelProperty(value = "智能体名称")
    private String title;

    /**
     * 智能体描述
     */
    @ExcelProperty(value = "智能体描述")
    private String description;

    /**
     * 智能体状态，N-正常，D-禁用
     */
    @ExcelProperty(value = "智能体状态，N-正常，D-禁用")
    private String status;

    /**
     * 智能体类型
     */
    private String mode;

    /**
     * 工作空间ID
     */
    private String workspace;


    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updatedTime;


    /**
     * 智能体的部门权限
     */
    private Collection<Long> departmentPrivileges;

    /**
     * 智能体的个人权限
     */
    private Collection<Long> personalPrivileges;

}
