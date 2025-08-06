package com.revopoint.ai.agent.bmsys.prompt.domain.bo;

import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTemplate;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.domain.BaseEntity;
import com.revopoint.ai.agent.bmsys.common.core.validate.*;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 提示词模版业务对象 prompt_template
 *
 * @author Jian Zhang
 * @date 2025-08-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PromptTemplate.class, reverseConvertGenerate = false)
public class PromptTemplateBo extends BaseEntity {

    /**
     * 提示词ID，ID编号
     */
    @NotNull(message = "提示词ID，ID编号不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 提示词标题
     */
    @NotBlank(message = "提示词标题不能为空", groups = {AddGroup.class, EditGroup.class})
    private String title;

    /**
     * 描述
     */
    @NotBlank(message = "描述不能为空", groups = {AddGroup.class, EditGroup.class})
    private String description;

    /**
     * 提示词内容
     */
    @NotBlank(message = "提示词内容不能为空", groups = {AddGroup.class, EditGroup.class})
    private String systemPrompt;

    /**
     * 推荐模型ID
     */
    private String model;

    /**
     * 推荐温度值
     */
    private BigDecimal temperature;

    /**
     * topP参数
     */
    private BigDecimal topP;

    /**
     * 频率惩罚
     */
    private BigDecimal frequencyPenalty;

    /**
     * 存在惩罚
     */
    private BigDecimal presencePenalty;

    /**
     * 是否开启联网搜索,N-否，Y-是
     */
    @NotNull(message = "是否开启联网搜索不能为空", groups = {AddGroup.class, EditGroup.class})
    private String searchMode;

    /**
     * mcp服务ID数组
     */
//    @NotBlank(message = "mcp服务ID数组不能为空", groups = { AddGroup.class, EditGroup.class })
    private String mcpServers;

    /**
     * 排序，越小越靠前
     */
    @NotNull(message = "排序不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long sortOrder;

    /**
     * 状态，N-正常，D-禁用
     */
    @NotBlank(message = "状态不能为空", groups = {AddGroup.class, EditGroup.class})
    private String status;


    /**
     * 标签ID（用于新增、修改时的标签关联）
     */
    private List<Long> tags;

}
