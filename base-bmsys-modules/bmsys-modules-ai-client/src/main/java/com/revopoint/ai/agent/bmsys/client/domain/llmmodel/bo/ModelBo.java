package com.revopoint.ai.agent.bmsys.client.domain.llmmodel.bo;

import com.revopoint.ai.agent.bmsys.client.domain.Model;
import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.domain.BaseEntity;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;

/**
 * 模型管理业务对象 model
 *
 * @author yyc
 * @date 2025-06-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Model.class, reverseConvertGenerate = false)
public class ModelBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 模型名称（唯一标识），格式: 厂商-模型名-版本
     */
    @NotBlank(message = "模型名称（唯一标识），格式: 厂商-模型名-版本不能为空", groups = {AddGroup.class})
    private String name;

    /**
     * 模型显示名称
     */
    @NotBlank(message = "模型显示名称不能为空", groups = {AddGroup.class})
    private String displayName;

    /**
     * 模型图标URL地址
     */
    @NotBlank(message = "模型图标URL地址不能为空", groups = {AddGroup.class})
    private String icon;

    /**
     * 模型功能描述
     */
    @NotBlank(message = "模型功能描述不能为空", groups = {AddGroup.class})
    private String description;

    /**
     * 上下文窗口大小（单位：tokens）
     */
    @NotNull(message = "上下文窗口大小（单位：tokens）不能为空", groups = {AddGroup.class})
    private Integer contextSize;

    /**
     * 模型类型: text/text2img/multimodal/embedding
     */
    @NotBlank(message = "模型类型不能为空", groups = {AddGroup.class})
    private String type;
    //    @NotEmpty(message = "模型能力列表不能为空", groups = { AddGroup.class, EditGroup.class })
    private ArrayList<String> abilityList;
    private String abilities;


    /**
     * 排序号，越小越靠前
     */
    @NotNull(message = "排序号不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer sortOrder;

    /**
     * 状态，N-正常，D-禁用
     */
    @NotBlank(message = "状态不能为空", groups = {AddGroup.class, EditGroup.class})
    private String status;

//    /**
//     * 创建时间
//     */
//    @NotNull(message = "创建时间不能为空", groups = { AddGroup.class, EditGroup.class })
//    private Date createdAt;
//
//    /**
//     * 更新时间
//     */
//    @NotNull(message = "更新时间不能为空", groups = { AddGroup.class, EditGroup.class })
//    private Date updatedAt;
}
