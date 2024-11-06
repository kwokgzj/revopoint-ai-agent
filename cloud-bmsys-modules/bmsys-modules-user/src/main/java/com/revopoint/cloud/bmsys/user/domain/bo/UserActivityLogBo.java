package com.revopoint.cloud.bmsys.user.domain.bo;

import com.revopoint.cloud.bmsys.user.domain.UserActivityLog;
import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.revopoint.cloud.bmsys.common.core.validate.AddGroup;
import com.revopoint.cloud.bmsys.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 用户日志业务对象 user_activity_log
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UserActivityLog.class, reverseConvertGenerate = false)
public class UserActivityLogBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotBlank(message = "主键ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String id;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long uid;

    /**
     * 类型
     */
    @NotBlank(message = "类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String actType;

    /**
     * 描述
     */
    @NotBlank(message = "描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String actDesc;

    /**
     * 操作IP
     */
    @NotBlank(message = "操作IP不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ip;

    /**
     * 地区
     */
    @NotBlank(message = "地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ipArea;

    /**
     * OS
     */
    @NotBlank(message = "OS不能为空", groups = { AddGroup.class, EditGroup.class })
    private String osType;

    /**
     * OS版本
     */
    @NotBlank(message = "OS版本不能为空", groups = { AddGroup.class, EditGroup.class })
    private String osVersion;

    /**
     * 软件
     */
    @NotBlank(message = "软件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String software;

    /**
     * 软件版本
     */
    @NotBlank(message = "软件版本不能为空", groups = { AddGroup.class, EditGroup.class })
    private String softwareVersion;

    /**
     * 数据地区
     */
    @NotBlank(message = "数据地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dzone;


}
