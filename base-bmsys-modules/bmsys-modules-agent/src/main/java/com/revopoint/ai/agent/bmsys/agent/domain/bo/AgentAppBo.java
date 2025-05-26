package com.revopoint.ai.agent.bmsys.agent.domain.bo;

import com.revopoint.ai.agent.bmsys.agent.domain.AgentApp;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.domain.BaseEntity;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collection;

/**
 * 通用智能体APP业务对象 agent_app
 *
 * @author Jian Zhang
 * @date 2025-05-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = AgentApp.class, reverseConvertGenerate = false)
public class AgentAppBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * APPID
     */
    @NotBlank(message = "APPID不能为空", groups = {EditGroup.class})
    private String appId;

    /**
     * APP秘钥
     */
    @NotBlank(message = "APP秘钥不能为空", groups = {EditGroup.class})
    private String appSecret;

    /**
     * Jwt公钥
     */
    @NotBlank(message = "Jwt公钥不能为空", groups = {EditGroup.class})
    private String appJwtPubKey;

    /**
     * Jwt私钥
     */
    @NotBlank(message = "Jwt私钥不能为空", groups = {EditGroup.class})
    private String appJwtPrivKey;

    /**
     * 名称
     */
    @NotBlank(message = "名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String title;

    /**
     * 描述
     */
    @NotBlank(message = "描述不能为空", groups = {EditGroup.class})
    private String description;

    /**
     * 链接
     */
    @NotBlank(message = "链接不能为空", groups = {AddGroup.class, EditGroup.class})
    private String url;

    /**
     * 类型：link-链接类型
     */
    @NotBlank(message = "类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String type;

    /**
     * logo
     */
    private String logo;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态，N-正常，D-禁用
     */
    @NotBlank(message = "状态不能为空", groups = {AddGroup.class, EditGroup.class})
    private String status;

    /**
     * token传递的参数名，默认client_token
     */
    private String tokenParamKey;


    /**
     * 智能体的部门权限
     */
    private Collection<Long> departmentPrivileges;

    /**
     * 智能体的个人权限
     */
    private Collection<Long> personalPrivileges;


}
