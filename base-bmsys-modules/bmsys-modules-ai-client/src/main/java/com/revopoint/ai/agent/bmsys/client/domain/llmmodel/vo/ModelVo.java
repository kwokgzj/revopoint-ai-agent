package com.revopoint.ai.agent.bmsys.client.domain.llmmodel.vo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.revopoint.ai.agent.bmsys.client.domain.Model;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.excel.annotation.ExcelDictFormat;
import com.revopoint.ai.agent.bmsys.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 模型管理视图对象 model
 *
 * @author yyc
 * @date 2025-06-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Model.class)
public class ModelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 模型名称（唯一标识），格式: 厂商-模型名-版本
     */
    @ExcelProperty(value = "模型名称")
    @ExcelDictFormat(readConverterExp = "唯=一标识")
    private String name;

    /**
     * 模型显示名称
     */
    @ExcelProperty(value = "模型显示名称")
    private String displayName;

    /**
     * 模型图标URL地址
     */
    @ExcelProperty(value = "模型图标URL地址")
    private String icon;

    /**
     * 模型功能描述
     */
    @ExcelProperty(value = "模型功能描述")
    private String description;

    /**
     * 上下文窗口大小（单位：tokens）
     */
    @ExcelProperty(value = "上下文窗口大小")
    @ExcelDictFormat(readConverterExp = "单=位：tokens")
    private Integer contextSize;

    /**
     * 模型类型: text/text2img/multimodal/embedding
     */
    @ExcelProperty(value = "模型类型")
    private String type;

    private ArrayList<String> abilityList;
    @ExcelProperty(value = "模型能力")
    private String abilities;

    /**
     * 排序号，越小越靠前
     */
    private Integer sortOrder;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createdAt;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updatedAt;

    /**
     * 状态，N-正常，D-禁用
     */
    private String status;

    public ArrayList<String> getAbilityList() {
        if (abilities != null) {
            return new ArrayList<>(Arrays.asList(abilities.split(",")));
        }
        return null;
    }
}
