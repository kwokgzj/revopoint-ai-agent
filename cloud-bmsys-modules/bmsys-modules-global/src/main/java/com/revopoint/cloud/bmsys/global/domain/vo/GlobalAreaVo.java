package com.revopoint.cloud.bmsys.global.domain.vo;

import com.revopoint.cloud.bmsys.global.domain.GlobalArea;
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
 * 地区名称视图对象 global_area
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = GlobalArea.class)
public class GlobalAreaVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @ExcelProperty(value = "ID")
    private Long id;

    /**
     * 地区码
     */
    @ExcelProperty(value = "地区码")
    private String areaCode;

    /**
     * 名称
     */
    @ExcelProperty(value = "名称")
    private String areaName;

    /**
     * 中文名称
     */
    @ExcelProperty(value = "中文名称")
    private String areaCnName;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Long sort;

    /**
     * 语言
     */
    @ExcelProperty(value = "语言")
    private String locale;


}
