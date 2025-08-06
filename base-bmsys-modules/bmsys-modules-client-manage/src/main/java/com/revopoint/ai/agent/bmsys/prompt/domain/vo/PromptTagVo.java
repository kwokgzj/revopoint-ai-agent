package com.revopoint.ai.agent.bmsys.prompt.domain.vo;

import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTag;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.ai.agent.bmsys.common.excel.annotation.ExcelDictFormat;
import com.revopoint.ai.agent.bmsys.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import com.revopoint.ai.agent.bmsys.common.core.validate.*;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


/**
 * 提示词标签管理视图对象 prompt_tag
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PromptTag.class)
public class PromptTagVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 标签ID
     */
    @ExcelProperty(value = "标签ID")
    private Long id;

    /**
     * 标签名称
     */
    @ExcelProperty(value = "标签名称")
    private String tagName;

    /**
     * 排序值，越小越靠前
     */
    @ExcelProperty(value = "排序值，越小越靠前")
    private Integer sortOrder;

    /**
     * 状态，N-正常，D-禁用
     */
    @ExcelProperty(value = "状态，N-正常，D-禁用")
    private String status;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;


}
