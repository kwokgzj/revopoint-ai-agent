package com.revopoint.cloud.bmsys.global.domain;

import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 地区域名对应对象 global_area_domain
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@TableName("global_area_domain")
public class GlobalAreaDomain implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 地区码
     */
    @TableId(value = "area_code")
    private String areaCode;

    /**
     * 域名
     */
    private String domain;

    /**
     * 数据源所在地
     */
    private String dzone;


}
