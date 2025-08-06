package com.revopoint.ai.agent.bmsys.prompt.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 模版与标签关联表
 * @TableName prompt_template_tag
 */
@TableName(value ="prompt_template_tag")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromptTemplateTag implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 模版ID
     */
    private Long templateId;

    /**
     * 标签ID
     */
    private Long tagId;


}