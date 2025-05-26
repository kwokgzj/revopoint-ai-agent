package com.revopoint.ai.agent.bmsys.system.dingtalk.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 钉钉用户信息对象 dingtalk_user
 *
 * @author Jian Zhang
 * @date 2025-03-26
 */
@Data
@TableName("dingtalk_user")
public class DingtalkUser implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 用户姓名
     */
    private String name;

    /**
     * 钉钉平台的UnionID
     */
    private String unionId;

    /**
     * 系统内用户ID
     */
    private Long sysUserId;

    /**
     * 钉钉平台的用户ID
     */
    private String dingtalkUserId;

    /**
     * 企业内的工号
     */
    private String jobNumber;

    /**
     * 钉钉绑定的手机号
     */
    private String mobile;

    /**
     * 状态，N-正常，D-禁用
     */
    private String status;

    private Date createTime;

    private Date updateTime;


}
