package com.revopoint.cloud.bmsys.global.domain.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.revopoint.cloud.bmsys.global.domain.GlobalConfig;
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
 * 全局配置视图对象 global_config
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = GlobalConfig.class)
public class GlobalConfigVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 自增主键
     */
    @TableId(value = "id")
    private Long id;


    /**
     * 配置键名
     */
    @ExcelProperty(value = "配置键名")
    private String configKey;

    /**
     * 配置内容
     */
    @ExcelProperty(value = "配置内容")
    private String configValue;

    /**
     * 配置说明
     */
    @ExcelProperty(value = "配置说明")
    private String description;


}
