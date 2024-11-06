package com.revopoint.cloud.bmsys.user.domain;

import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 用户日志对象 user_activity_log
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Data
@TableName("user_activity_log")
public class UserActivityLog implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private String id;

    /**
     * 用户ID
     */
    private Long uid;

    /**
     * 类型
     */
    private String actType;

    /**
     * 描述
     */
    private String actDesc;

    /**
     * 操作IP
     */
    private String ip;

    /**
     * 地区
     */
    private String ipArea;

    /**
     * OS
     */
    private String osType;

    /**
     * OS版本
     */
    private String osVersion;

    /**
     * 软件
     */
    private String software;

    /**
     * 软件版本
     */
    private String softwareVersion;

    /**
     * 数据地区
     */
    private String dzone;


    /**
     * 操作时间
     */
    private Date createTime;





}
