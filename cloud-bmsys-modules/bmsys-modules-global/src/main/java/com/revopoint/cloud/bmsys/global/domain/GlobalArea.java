package com.revopoint.cloud.bmsys.global.domain;

import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 地区名称对象 global_area
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@TableName("global_area")
public class GlobalArea implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Long id;

    /**
     * 地区码
     */
    private String areaCode;

    /**
     * 名称
     */
    private String areaName;

    /**
     * 中文名称
     */
    private String areaCnName;

    /**
     * 排序
     */
    private Long sort;

    /**
     * 语言
     */
    private String locale;


}
