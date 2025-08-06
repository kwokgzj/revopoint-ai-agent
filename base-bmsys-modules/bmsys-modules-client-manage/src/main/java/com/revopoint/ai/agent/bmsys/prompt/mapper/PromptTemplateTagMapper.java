package com.revopoint.ai.agent.bmsys.prompt.mapper;

import com.revopoint.ai.agent.bmsys.prompt.domain.PromptTemplateTag;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

/**
* @author zhangjian
* @description 针对表【prompt_template_tag(模版与标签关联表)】的数据库操作Mapper
* @createDate 2025-08-05 17:20:54
* @Entity com.revopoint.ai.agent.bmsys.prompt.domain.PromptTemplateTag
*/
public interface PromptTemplateTagMapper extends BaseMapper<PromptTemplateTag> {

    /**
     * 根据模板ID删除关联关系
     * @param templateId 模板ID
     * @return 删除的记录数
     */
    @Delete("DELETE FROM prompt_template_tag WHERE template_id = #{templateId}")
    int deleteByTemplateId(@Param("templateId") Long templateId);

    /**
     * 根据标签ID查询关联的模板数量
     * @param tagId 标签ID
     * @return 关联的模板数量
     */
    @Select("SELECT COUNT(*) FROM prompt_template_tag WHERE tag_id = #{tagId}")
    int countByTagId(@Param("tagId") Long tagId);

    /**
     * 根据模板ID查询关联的标签ID列表
     * @param templateId 模板ID
     * @return 标签ID列表
     */
    @Select("SELECT tag_id FROM prompt_template_tag WHERE template_id = #{templateId}")
    List<Long> selectTagIdsByTemplateId(@Param("templateId") Long templateId);

    /**
     * 批量插入模板标签关联
     * @param templateTags 关联列表
     * @return 插入的记录数
     */
    int insertBatch(@Param("list") List<PromptTemplateTag> templateTags);

    /**
     * 根据模板ID列表批量查询关联关系
     * @param templateIds 模板ID列表
     * @return 关联关系列表
     */
    @Select("<script>" +
            "SELECT template_id, tag_id FROM prompt_template_tag WHERE template_id IN " +
            "<foreach collection='templateIds' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    List<PromptTemplateTag> selectByTemplateIds(@Param("templateIds") List<Long> templateIds);

}




