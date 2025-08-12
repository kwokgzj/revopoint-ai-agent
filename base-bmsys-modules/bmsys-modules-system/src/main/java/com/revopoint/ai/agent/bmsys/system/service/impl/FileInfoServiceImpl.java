/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file FileInfoServiceImpl.java
 *   @brief 文件信息服务实现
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

package com.revopoint.ai.agent.bmsys.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.revopoint.ai.agent.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.system.domain.FileInfo;
import com.revopoint.ai.agent.bmsys.system.domain.bo.FileInfoBo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.FileInfoVo;
import com.revopoint.ai.agent.bmsys.system.mapper.FileInfoMapper;
import com.revopoint.ai.agent.bmsys.system.service.IFileInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 文件信息服务实现
 *
 * @author AI Assistant
 * @date 2025/01/27
 */
@RequiredArgsConstructor
@Service
public class FileInfoServiceImpl implements IFileInfoService {

    private final FileInfoMapper baseMapper;

    @Override
    public FileInfoVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public TableDataInfo<FileInfoVo> queryPageList(FileInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<FileInfo> lqw = buildQueryWrapper(bo);
        Page<FileInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    private LambdaQueryWrapper<FileInfo> buildQueryWrapper(FileInfoBo bo) {
        LambdaQueryWrapper<FileInfo> lqw = new LambdaQueryWrapper<FileInfo>();
        lqw.like(StringUtils.isNotBlank(bo.getFileName()), FileInfo::getFileName, bo.getFileName());
        lqw.eq(StringUtils.isNotBlank(bo.getFilePath()), FileInfo::getFilePath, bo.getFilePath());
        lqw.eq(bo.getFileSize() != null, FileInfo::getFileSize, bo.getFileSize());
        lqw.eq(StringUtils.isNotBlank(bo.getInternalUrl()), FileInfo::getInternalUrl, bo.getInternalUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getExternalUrl()), FileInfo::getExternalUrl, bo.getExternalUrl());
        lqw.eq(bo.getUserId() != null, FileInfo::getUserId, bo.getUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), FileInfo::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getClientType()), FileInfo::getClientType, bo.getClientType());
        return lqw;
    }

    @Override
    public Boolean insertByBo(FileInfoBo bo) {
        FileInfo add = new FileInfo();
        BeanUtils.copyProperties(bo, add);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(FileInfoBo bo) {
        FileInfo update = MapstructUtils.convert(bo, FileInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体对象
     */
    private void validEntityBeforeSave(FileInfo entity) {
        // TODO 做一些数据校验，如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Long[] ids) {
        return baseMapper.deleteBatchIds(List.of(ids)) > 0;
    }
}


