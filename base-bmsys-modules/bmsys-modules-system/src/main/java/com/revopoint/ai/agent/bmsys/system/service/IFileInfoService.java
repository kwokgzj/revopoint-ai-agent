/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file IFileInfoService.java
 *   @brief 文件信息服务接口
 *
 *   @author AI Assistant
 *   @version 1.0.0
 *   @date 2025-01-27
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-01-27   | 1.0.0      | AI Assistant | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/

package com.revopoint.ai.agent.bmsys.system.service;

import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.system.domain.bo.FileInfoBo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.FileInfoVo;

/**
 * 文件信息服务接口
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
public interface IFileInfoService {

    /**
     * 查询文件信息
     *
     * @param id 主键
     * @return 文件信息
     */
    FileInfoVo queryById(Long id);

    /**
     * 分页查询文件信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 文件信息列表
     */
    TableDataInfo<FileInfoVo> queryPageList(FileInfoBo bo, PageQuery pageQuery);

    /**
     * 新增文件信息
     *
     * @param bo 文件信息
     * @return 是否成功
     */
    Boolean insertByBo(FileInfoBo bo);

    /**
     * 修改文件信息
     *
     * @param bo 文件信息
     * @return 是否成功
     */
    Boolean updateByBo(FileInfoBo bo);

    /**
     * 校验并批量删除文件信息
     *
     * @param ids 主键集合
     * @return 是否成功
     */
    Boolean deleteWithValidByIds(Long[] ids);
}


