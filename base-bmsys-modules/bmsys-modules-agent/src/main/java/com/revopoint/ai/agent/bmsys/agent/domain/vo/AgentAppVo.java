package com.revopoint.ai.agent.bmsys.agent.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.ai.agent.bmsys.agent.domain.AgentApp;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;


/**
 * 通用智能体APP视图对象 agent_app
 *
 * @author Jian Zhang
 * @date 2025-05-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AgentApp.class)
public class AgentAppVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * APPID
     */
    @ExcelProperty(value = "APPID")
    private String appId;

    /**
     * APP秘钥
     */
    @ExcelProperty(value = "APP秘钥")
    private String appSecret;

    /**
     * Jwt公钥
     */
    @ExcelProperty(value = "Jwt公钥")
    private String appJwtPubKey;

    /**
     * Jwt私钥
     */
    @ExcelProperty(value = "Jwt私钥")
    private String appJwtPrivKey;

    /**
     * 名称
     */
    @ExcelProperty(value = "名称")
    private String title;

    /**
     * 描述
     */
    @ExcelProperty(value = "描述")
    private String description;

    /**
     * 链接
     */
    @ExcelProperty(value = "链接")
    private String url;

    /**
     * 类型：link-链接类型
     */
    @ExcelProperty(value = "类型：link-链接类型")
    private String type;

    /**
     * logo
     */
    @ExcelProperty(value = "logo")
    private String logo;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remark;

    /**
     * 状态，N-正常，D-禁用
     */
    @ExcelProperty(value = "状态，N-正常，D-禁用")
    private String status;

    /**
     * token传递的参数名，默认client_token
     */
    @ExcelProperty(value = "token传递的参数名，默认client_token")
    private String tokenParamKey;

    /**
     * 创建日期
     */
    @ExcelProperty(value = "创建日期")
    private Date createTime;



    /**
     * 智能体的部门权限
     */
    private Collection<Long> departmentPrivileges;

    /**
     * 智能体的个人权限
     */
    private Collection<Long> personalPrivileges;


}
