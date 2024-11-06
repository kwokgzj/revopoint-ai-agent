package com.revopoint.cloud.bmsys.global.domain.vo;

import com.revopoint.cloud.bmsys.global.domain.GlobalAreaDomain;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.cloud.bmsys.common.excel.annotation.ExcelDictFormat;
import com.revopoint.cloud.bmsys.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 地区域名对应视图对象 global_area_domain
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = GlobalAreaDomain.class)
public class GlobalAreaDomainVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 地区码
     */
    @ExcelProperty(value = "地区码")
    private String areaCode;

    /**
     * 域名
     */
    @ExcelProperty(value = "域名")
    private String domain;

    /**
     * 数据源所在地
     */
    @ExcelProperty(value = "数据源所在地", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "zone_type")
    private String dzone;


}
