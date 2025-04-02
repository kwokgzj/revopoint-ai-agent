package com.revopoint.ai.agent.bmsys.system.domain.bo;

import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.system.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.domain.BaseEntity;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 智能体APP管理业务对象 dify_app
 *
 * @author Jian Zhang
 * @date 2025-03-31
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = DifyApp.class, reverseConvertGenerate = false)
public class DifyAppBo extends BaseEntity {

    @NotNull(message = "智能体ID不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 智能体ID
     */
    @NotBlank(message = "智能体ID不能为空", groups = {AddGroup.class})
    private String appId;

    /**
     * 聊天页面Code
     */
    @NotBlank(message = "聊天页面Code不能为空", groups = {AddGroup.class})
    private String appCode;

    /**
     * 工作空间ID
     */
    @NotBlank(message = "工作空间ID不能为空", groups = {AddGroup.class})
    private String workspace;

    /**
     * 智能体名称
     */
    @NotBlank(message = "智能体名称不能为空", groups = {AddGroup.class})
    private String title;

    /**
     * 智能体描述
     */
    private String description;

    /**
     * 智能体状态，N-正常，D-禁用
     */
    @NotBlank(message = "智能体状态不能为空", groups = {AddGroup.class, EditGroup.class})
    private String status;

    /**
     * 更新时间
     */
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
