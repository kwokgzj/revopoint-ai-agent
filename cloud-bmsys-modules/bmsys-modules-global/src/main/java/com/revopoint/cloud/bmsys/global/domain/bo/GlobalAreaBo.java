package com.revopoint.cloud.bmsys.global.domain.bo;

import com.revopoint.cloud.bmsys.global.domain.GlobalArea;
import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.revopoint.cloud.bmsys.common.core.validate.AddGroup;
import com.revopoint.cloud.bmsys.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 地区名称业务对象 global_area
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = GlobalArea.class, reverseConvertGenerate = false)
public class GlobalAreaBo extends BaseEntity {

    /**
     * ID
     */
    private Long id;
    /**
     * 地区码
     */
    @NotBlank(message = "地区码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCode;

    /**
     * 名称
     */
    @NotBlank(message = "名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaName;

    /**
     * 中文名称
     */
    @NotBlank(message = "中文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaCnName;

    /**
     * 排序
     */
    @NotNull(message = "排序不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sort;

    /**
     * 语言
     */
    @NotBlank(message = "语言不能为空", groups = { AddGroup.class, EditGroup.class })
    private String locale;


}
