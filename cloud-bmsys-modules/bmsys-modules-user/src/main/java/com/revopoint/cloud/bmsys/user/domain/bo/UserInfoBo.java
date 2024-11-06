package com.revopoint.cloud.bmsys.user.domain.bo;

import com.revopoint.cloud.bmsys.user.domain.UserInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.revopoint.cloud.bmsys.common.core.validate.AddGroup;
import com.revopoint.cloud.bmsys.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 用户信息业务对象 user_info
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UserInfo.class, reverseConvertGenerate = false)
public class UserInfoBo extends BaseEntity {

    /**
     * 内部ID
     */
    @NotBlank(message = "内部ID不能为空", groups = {  })
    private String id;

    /**
     * 用户ID
     */
    @NotBlank(message = "用户ID不能为空", groups = {  })
    private String userId;

    /**
     * 邮箱
     */
    @NotBlank(message = "邮箱不能为空", groups = { AddGroup.class, EditGroup.class })
    private String email;

    /**
     * 所在地区
     */
    @NotBlank(message = "所在地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 用户状态
     */
    @NotBlank(message = "用户状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userStatus;

    /**
     * 注册时间
     */
    @NotNull(message = "注册时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date registerTime;

    /**
     * 数据地区
     */
    @NotBlank(message = "数据地区不能为空", groups = { AddGroup.class })
    private String dzone;


}
