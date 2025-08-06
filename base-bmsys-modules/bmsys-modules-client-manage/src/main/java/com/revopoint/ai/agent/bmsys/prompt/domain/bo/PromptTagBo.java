package com.revopoint.ai.agent.bmsys.prompt.domain.bo;

import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTag;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.domain.BaseEntity;
import com.revopoint.ai.agent.bmsys.common.core.validate.*;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;

/**
 * 提示词标签管理业务对象 prompt_tag
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PromptTag.class, reverseConvertGenerate = false)
public class PromptTagBo extends BaseEntity {

    /**
     * 标签ID
     */
    @NotNull(message = "标签ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 标签名称
     */
    @NotBlank(message = "标签名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tagName;

    /**
     * 排序值，越小越靠前
     */
    @NotNull(message = "排序值，越小越靠前不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer sortOrder;

    /**
     * 状态，N-正常，D-禁用
     */
    @NotBlank(message = "状态，N-正常，D-禁用不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;


}
