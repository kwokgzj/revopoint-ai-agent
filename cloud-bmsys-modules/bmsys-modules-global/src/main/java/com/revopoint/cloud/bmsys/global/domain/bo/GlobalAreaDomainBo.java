package com.revopoint.cloud.bmsys.global.domain.bo;

import com.revopoint.cloud.bmsys.global.domain.GlobalAreaDomain;
import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.revopoint.cloud.bmsys.common.core.validate.AddGroup;
import com.revopoint.cloud.bmsys.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 地区域名对应业务对象 global_area_domain
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = GlobalAreaDomain.class, reverseConvertGenerate = false)
public class GlobalAreaDomainBo extends BaseEntity {

    /**
     * 地区码
     */
    @NotBlank(message = "地区码不能为空", groups = { AddGroup.class })
    private String areaCode;

    /**
     * 域名
     */
    @NotBlank(message = "域名不能为空")
    private String domain;

    /**
     * 数据源所在地
     */
    @NotBlank(message = "数据源所在地不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dzone;


}
