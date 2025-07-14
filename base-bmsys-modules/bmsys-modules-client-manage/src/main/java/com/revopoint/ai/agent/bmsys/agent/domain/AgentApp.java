package com.revopoint.ai.agent.bmsys.agent.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 通用智能体APP对象 agent_app
 *
 * @author Jian Zhang
 * @date 2025-05-07
 */
@Data
@TableName("agent_app")
public class AgentApp implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * APPID
     */
    private String appId;

    /**
     * APP秘钥
     */
    private String appSecret;

    /**
     * Jwt公钥
     */
    private String appJwtPubKey;

    /**
     * Jwt私钥
     */
    private String appJwtPrivKey;

    /**
     * 名称
     */
    private String title;

    /**
     * 描述
     */
    private String description;

    /**
     * 链接
     */
    private String url;

    /**
     * 类型：link-链接类型
     */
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
    private String status;

    /**
     * token传递的参数名，默认client_token
     */
    private String tokenParamKey;

    private Date createTime;
    private Long createBy;
    private Date updateTime;

}
