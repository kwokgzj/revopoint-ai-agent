package com.revopoint.ai.agent.bmsys.prompt.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 模版与标签关联表
 * @TableName prompt_template_tag
 */
@TableName(value ="prompt_template_tag")
@Data
public class PromptTemplateTag implements Serializable {
    /**
     * 模版ID
     */
    @TableId
    private Long template_id;

    /**
     * 标签ID
     */
    private Long tag_id;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}