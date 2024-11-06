package com.revopoint.cloud.bmsys.user.domain;

import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户信息对象 user_info
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Data
@TableName("user_info")
public class UserInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 内部ID
     */
    @TableId(value = "id")
    private String id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 密码
     */
    private String password;

    /**
     * 所在地区
     */
    private String areaCode;

    /**
     * 用户状态
     */
    private String userStatus;

    /**
     * 注册时间
     */
    private Date registerTime;

    /**
     * 注销时间
     */
    private Date unregisterTime;

    /**
     * 数据地区
     */
    private String dzone;


}
