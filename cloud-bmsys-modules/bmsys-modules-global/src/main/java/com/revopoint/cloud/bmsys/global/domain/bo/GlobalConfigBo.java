package com.revopoint.cloud.bmsys.global.domain.bo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.revopoint.cloud.bmsys.global.domain.GlobalConfig;
import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.revopoint.cloud.bmsys.common.core.validate.AddGroup;
import com.revopoint.cloud.bmsys.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 全局配置业务对象 global_config
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = GlobalConfig.class, reverseConvertGenerate = false)
public class GlobalConfigBo extends BaseEntity {

    /**
     * 自增主键
     */
    @TableId(value = "id")
    private Long id;


    /**
     * 配置键名
     */
    @NotBlank(message = "配置键名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String configKey;

    /**
     * 配置内容
     */
    @NotBlank(message = "配置内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String configValue;

    /**
     * 配置说明
     */
    @NotBlank(message = "配置说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String description;


}
