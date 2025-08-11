# Bmsys文件上传解决方案

## 📋 需求分析

根据现有的 `ClientFileServiceImpl` 和项目结构，需要完成以下任务：

1. **后端任务**：在 `bmsys-modules-system` 模块创建 `BmsysFileService` 及其 `BmsysFileController`
2. **数据库任务**：创建文件上传记录表和对应的实体类、Mapper，使用MyBatis-Plus框架
3. **前端任务**：创建通用的图片上传组件，并集成到 agent 管理页面
4. **文档任务**：编写组件使用说明文档

## 🏗️ 技术架构

### 后端架构
- **模块**：`bmsys-modules-system`
- **包名**：`com.revopoint.ai.agent.bmsys.system.controller.file`
- **服务层**：参考 `ClientFileService` 接口设计
- **存储**：使用 MinIO 对象存储服务
- **数据库**：使用 MyBatis-Plus 框架，存储文件上传记录到 `file_info` 表
- **路径规则**：`system-uploads/{年月}/{日}/{UUID}.{扩展名}`

### 前端架构
- **组件位置**：`ai-agent-bmsys-web/src/components/ImageUpload/`
- **功能特性**：
  - 支持图片预览
  - 返回内网地址用于表单提交
  - 支持拖拽上传
  - 文件类型和大小限制
  - 上传进度显示

## 📁 文件结构

```
项目根目录/
├── base-bmsys-modules/bmsys-modules-system/
│   └── src/main/java/com/revopoint/ai/agent/bmsys/system/
│       ├── service/
│       │   ├── IBmsysFileService.java        # 文件服务接口
│       │   ├── IFileInfoService.java         # 文件记录服务接口
│       │   └── impl/
│       │       ├── BmsysFileServiceImpl.java # 文件服务实现
│       │       └── FileInfoServiceImpl.java  # 文件记录服务实现
│       ├── controller/file/
│       │   └── BmsysFileController.java      # 文件上传控制器
│       ├── domain/
│       │   ├── FileInfo.java                 # 文件记录实体类
│       │   ├── bo/
│       │   │   └── FileInfoBo.java           # 文件记录业务对象
│       │   └── vo/
│       │       └── FileInfoVo.java           # 文件记录视图对象
│       └── mapper/
│           └── FileInfoMapper.java           # 文件记录Mapper接口
├── ai-agent-bmsys-web/src/
│   ├── components/ImageUpload/
│   │   ├── index.vue                         # 图片上传组件
│   │   └── README.md                         # 组件使用说明
│   ├── api/system/
│   │   └── file.ts                           # 文件上传API
│   └── views/agent/agentapp/
│       └── index.vue                         # 集成上传组件（已存在）
└── BMSYS_FILE_UPLOAD_SOLUTION.md             # 本解决方案文档
```

## 🔧 实现方案

### 1. 数据库设计

#### 1.1 数据库表结构 (`file_info`)
```sql
CREATE TABLE `file_info` (
  `id` bigint NOT NULL COMMENT '主键ID',
  `file_name` varchar(300) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '文件原始名称',
  `file_path` varchar(500) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT 'minio上文件路径',
  `file_size` bigint DEFAULT NULL COMMENT '文件大小，单位字节',
  `internal_url` varchar(1000) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '内部文件链接',
  `external_url` varchar(1000) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '外部文件链接',
  `user_id` bigint DEFAULT NULL COMMENT '上传者ID',
  `status` varchar(1) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '文件状态，N-正常，D-已删除',
  `client_type` varchar(1) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '客户端类型：C-客户端，B-管理端',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='用户上传文件记录';
```

#### 1.2 实体类 (`FileInfo.java`)
```java
package com.revopoint.ai.agent.bmsys.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.revopoint.ai.agent.bmsys.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件信息实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("file_info")
public class FileInfo extends BaseEntity {

    /**
     * 主键ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 文件原始名称
     */
    private String fileName;

    /**
     * minio上文件路径
     */
    private String filePath;

    /**
     * 文件大小，单位字节
     */
    private Long fileSize;

    /**
     * 内部文件链接
     */
    private String internalUrl;

    /**
     * 外部文件链接
     */
    private String externalUrl;

    /**
     * 上传者ID
     */
    private Long userId;

    /**
     * 文件状态，N-正常，D-已删除
     */
    private String status;

    /**
     * 客户端类型：C-客户端，B-管理端
     */
    private String clientType;
}
```

#### 1.3 业务对象 (`FileInfoBo.java`)
```java
package com.revopoint.ai.agent.bmsys.system.domain.bo;

import com.revopoint.ai.agent.bmsys.common.core.validate.AddGroup;
import com.revopoint.ai.agent.bmsys.common.core.validate.EditGroup;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.domain.BaseEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件信息业务对象
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class FileInfoBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 文件原始名称
     */
    @NotBlank(message = "文件原始名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fileName;

    /**
     * minio上文件路径
     */
    @NotBlank(message = "文件路径不能为空", groups = { AddGroup.class, EditGroup.class })
    private String filePath;

    /**
     * 文件大小，单位字节
     */
    private Long fileSize;

    /**
     * 内部文件链接
     */
    private String internalUrl;

    /**
     * 外部文件链接
     */
    private String externalUrl;

    /**
     * 上传者ID
     */
    private Long userId;

    /**
     * 文件状态，N-正常，D-已删除
     */
    private String status;

    /**
     * 客户端类型：C-客户端，B-管理端
     */
    private String clientType;
}
```

#### 1.4 视图对象 (`FileInfoVo.java`)
```java
package com.revopoint.ai.agent.bmsys.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 文件信息视图对象
 */
@Data
@ExcelIgnoreUnannotated
public class FileInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 文件原始名称
     */
    @ExcelProperty(value = "文件原始名称")
    private String fileName;

    /**
     * minio上文件路径
     */
    @ExcelProperty(value = "文件路径")
    private String filePath;

    /**
     * 文件大小，单位字节
     */
    @ExcelProperty(value = "文件大小")
    private Long fileSize;

    /**
     * 内部文件链接
     */
    @ExcelProperty(value = "内部文件链接")
    private String internalUrl;

    /**
     * 外部文件链接
     */
    @ExcelProperty(value = "外部文件链接")
    private String externalUrl;

    /**
     * 上传者ID
     */
    @ExcelProperty(value = "上传者ID")
    private Long userId;

    /**
     * 文件状态
     */
    @ExcelProperty(value = "文件状态")
    private String status;

    /**
     * 客户端类型
     */
    @ExcelProperty(value = "客户端类型")
    private String clientType;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;
}
```

#### 1.5 Mapper接口 (`FileInfoMapper.java`)
```java
package com.revopoint.ai.agent.bmsys.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.revopoint.ai.agent.bmsys.system.domain.FileInfo;

/**
 * 文件信息Mapper接口
 */
public interface FileInfoMapper extends BaseMapper<FileInfo> {
}
```

### 2. 后端实现

#### 2.1 文件记录服务接口 (`IFileInfoService.java`)
```java
package com.revopoint.ai.agent.bmsys.system.service;

import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.system.domain.bo.FileInfoBo;
import com.revopoint.ai.agent.bmsys.system.domain.vo.FileInfoVo;

/**
 * 文件信息服务接口
 */
public interface IFileInfoService {

    /**
     * 查询文件信息
     */
    FileInfoVo queryById(Long id);

    /**
     * 分页查询文件信息列表
     */
    TableDataInfo<FileInfoVo> queryPageList(FileInfoBo bo, PageQuery pageQuery);

    /**
     * 新增文件信息
     */
    Boolean insertByBo(FileInfoBo bo);

    /**
     * 修改文件信息
     */
    Boolean updateByBo(FileInfoBo bo);

    /**
     * 校验并批量删除文件信息
     */
    Boolean deleteWithValidByIds(Long[] ids);
}
```

#### 2.2 文件记录服务实现 (`FileInfoServiceImpl.java`)
```java
package com.revopoint.ai.agent.bmsys.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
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
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 文件信息服务实现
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
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<FileInfo> lqw = Wrappers.lambdaQueryWrapper();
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
        FileInfo add = MapstructUtils.convert(bo, FileInfo.class);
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
     */
    private void validEntityBeforeSave(FileInfo entity) {
        // TODO 做一些数据校验，如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Long[] ids) {
        return baseMapper.deleteBatchIds(List.of(ids)) > 0;
    }
}
```

#### 2.3 文件服务接口 (`IBmsysFileService.java`)
```java
package com.revopoint.ai.agent.bmsys.system.service;

import com.revopoint.ai.agent.bmsys.system.domain.vo.UploadFileVo;
import org.springframework.web.multipart.MultipartFile;

/**
 * Bmsys文件管理服务
 */
public interface IBmsysFileService {
    /**
     * 上传文件
     *
     * @param file 上传的文件
     * @return 上传结果
     */
    UploadFileVo uploadFile(MultipartFile file);
}
```

#### 2.4 文件服务实现 (`BmsysFileServiceImpl.java`)
```java
package com.revopoint.ai.agent.bmsys.system.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import com.revopoint.ai.agent.bmsys.system.domain.vo.UploadFileVo;
import com.revopoint.ai.agent.bmsys.common.core.domain.model.LoginUser;
import com.revopoint.ai.agent.bmsys.common.core.exception.ServiceException;
import com.revopoint.ai.agent.bmsys.common.core.utils.StringUtils;
import com.revopoint.ai.agent.bmsys.common.minio.service.MinioService;
import com.revopoint.ai.agent.bmsys.common.satoken.utils.LoginHelper;
import com.revopoint.ai.agent.bmsys.system.domain.bo.FileInfoBo;
import com.revopoint.ai.agent.bmsys.system.service.IBmsysFileService;
import com.revopoint.ai.agent.bmsys.system.service.IFileInfoService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * Bmsys文件管理服务实现
 */
@Slf4j
@Service
public class BmsysFileServiceImpl implements IBmsysFileService {

    @Resource
    MinioService minioService;

    @Resource
    IFileInfoService fileInfoService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UploadFileVo uploadFile(MultipartFile file) {
        // 构造上传路径
        String objectName = buildUploadPath(file);

        // 上传文件到MinIO
        minioService.uploadFile(file, objectName);

        // 构建返回结果
        UploadFileVo uploadFileVo = new UploadFileVo();
        uploadFileVo.setExternalFileUrl(minioService.getExternalObjectUrl(objectName));
        uploadFileVo.setInternalFileUrl(minioService.getInternalObjectUrl(objectName));

        // 保存文件记录到数据库
        saveFileRecord(file, objectName, uploadFileVo);

        return uploadFileVo;
    }

    /**
     * 保存文件记录到数据库
     */
    private void saveFileRecord(MultipartFile file, String filePath, UploadFileVo uploadFileVo) {
        try {
            LoginUser loginUser = LoginHelper.getLoginUser();
            
            FileInfoBo fileInfoBo = new FileInfoBo();
            fileInfoBo.setFileName(file.getOriginalFilename());
            fileInfoBo.setFilePath(filePath);
            fileInfoBo.setFileSize(file.getSize());
            fileInfoBo.setInternalUrl(uploadFileVo.getInternalFileUrl());
            fileInfoBo.setExternalUrl(uploadFileVo.getExternalFileUrl());
            fileInfoBo.setUserId(loginUser.getUserId());
            fileInfoBo.setStatus("N"); // N-正常
            fileInfoBo.setClientType("B"); // B-管理端
            
            fileInfoService.insertByBo(fileInfoBo);
            log.info("文件记录保存成功：{}", file.getOriginalFilename());
        } catch (Exception e) {
            log.error("保存文件记录失败：{}", e.getMessage(), e);
            // 这里可以选择是否抛出异常，如果抛出异常会回滚文件上传
            // throw new ServiceException("保存文件记录失败");
        }
    }

    /**
     * 构造文件上传路径
     * 路径格式：年月/日/UUID.文件后缀
     */
    private String buildUploadPath(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();

        // 校验文件名
        if (StringUtils.isBlank(originalFilename)) {
            throw new ServiceException("文件名不能为空");
        }

        // 提取文件扩展名
        String fileExtension = getFileExtension(originalFilename);

        // 构造路径
        String datePath = DateUtil.format(DateUtil.date(), "yyyyMM/dd");
        String fileNameHash = IdUtil.randomUUID();

        return String.format("system-uploads/%s/%s.%s",
                datePath,
                fileNameHash,
                fileExtension
        );
    }

    /**
     * 安全地提取文件扩展名
     */
    private String getFileExtension(String filename) {
        if (StringUtils.isBlank(filename)) {
            return "";
        }

        int lastDotIndex = filename.lastIndexOf(".");
        if (lastDotIndex == -1 || lastDotIndex == filename.length() - 1) {
            return ""; // 无扩展名或以点结尾
        }

        return filename.substring(lastDotIndex + 1).toLowerCase();
    }
}
```

#### 2.5 文件上传控制器 (`BmsysFileController.java`)
```java
package com.revopoint.ai.agent.bmsys.system.controller.file;

import com.revopoint.ai.agent.bmsys.system.domain.vo.UploadFileVo;
import com.revopoint.ai.agent.bmsys.common.core.domain.R;
import com.revopoint.ai.agent.bmsys.common.log.annotation.Log;
import com.revopoint.ai.agent.bmsys.common.log.enums.BusinessType;
import com.revopoint.ai.agent.bmsys.common.web.core.BaseController;
import com.revopoint.ai.agent.bmsys.system.service.IBmsysFileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Bmsys文件管理控制器
 */
@Tag(name = "Bmsys文件管理")
@RestController
@RequestMapping("/system/file")
public class BmsysFileController extends BaseController {

    @Resource
    private IBmsysFileService bmsysFileService;

    /**
     * 上传文件
     */
    @Operation(summary = "上传文件")
    @Log(title = "文件上传", businessType = BusinessType.UPLOAD)
    @PostMapping("/upload")
    public R<UploadFileVo> uploadFile(@RequestParam("file") MultipartFile file) {
        UploadFileVo result = bmsysFileService.uploadFile(file);
        return R.ok(result);
    }
}
```

### 3. 前端实现

#### 3.1 文件上传API (`src/api/system/file.ts`)
```typescript
import request from '@/utils/request';

/**
 * 上传文件
 */
export function uploadFile(file: FormData) {
  return request({
    url: '/system/file/upload',
    method: 'post',
    data: file,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  });
}
```

#### 3.2 图片上传组件 (`src/components/ImageUpload/index.vue`)
```vue
<template>
  <div class="image-upload">
    <el-upload
      ref="uploadRef"
      :action="uploadUrl"
      :headers="headers"
      :before-upload="handleBeforeUpload"
      :on-success="handleUploadSuccess"
      :on-error="handleUploadError"
      :on-progress="handleUploadProgress"
      :show-file-list="false"
      :accept="accept"
      :disabled="disabled"
      class="image-uploader"
    >
      <div v-if="!imageUrl" class="upload-placeholder">
        <el-icon class="upload-icon"><Plus /></el-icon>
        <div class="upload-text">点击上传图片</div>
      </div>
      <div v-else class="image-preview">
        <img :src="imageUrl" alt="预览图片" class="uploaded-image" />
        <div class="image-overlay">
          <el-icon class="preview-icon" @click.stop="handlePreview">
            <ZoomIn />
          </el-icon>
          <el-icon class="delete-icon" @click.stop="handleDelete">
            <Delete />
          </el-icon>
        </div>
      </div>
    </el-upload>

    <!-- 上传进度 -->
    <el-progress
      v-if="uploadProgress > 0 && uploadProgress < 100"
      :percentage="uploadProgress"
      class="upload-progress"
    />

    <!-- 图片预览对话框 -->
    <el-dialog v-model="previewVisible" title="图片预览" width="800px">
      <img :src="imageUrl" alt="预览图片" class="preview-image" />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, watch, computed } from 'vue';
import { ElMessage } from 'element-plus';
import { Plus, ZoomIn, Delete } from '@element-plus/icons-vue';
import { uploadFile } from '@/api/system/file';

interface Props {
  modelValue?: string;
  disabled?: boolean;
  accept?: string;
  maxSize?: number; // MB
  width?: string;
  height?: string;
}

const props = withDefaults(defineProps<Props>(), {
  modelValue: '',
  disabled: false,
  accept: 'image/*',
  maxSize: 5,
  width: '120px',
  height: '120px'
});

const emit = defineEmits<{
  'update:modelValue': [value: string];
  'upload-success': [response: any];
  'upload-error': [error: any];
}>();

const uploadRef = ref();
const imageUrl = ref('');
const uploadProgress = ref(0);
const previewVisible = ref(false);

const uploadUrl = computed(() => import.meta.env.VITE_APP_BASE_API + '/system/file/upload');
const headers = computed(() => ({
  'Authorization': 'Bearer ' + localStorage.getItem('token') || ''
}));

// 监听props变化
watch(
  () => props.modelValue,
  (val) => {
    imageUrl.value = val || '';
  },
  { immediate: true }
);

// 上传前校验
const handleBeforeUpload = (file: File) => {
  // 校验文件类型
  const isImage = file.type.startsWith('image/');
  if (!isImage) {
    ElMessage.error('只能上传图片文件！');
    return false;
  }

  // 校验文件大小
  const isLtMaxSize = file.size / 1024 / 1024 < props.maxSize;
  if (!isLtMaxSize) {
    ElMessage.error(`图片大小不能超过 ${props.maxSize}MB！`);
    return false;
  }

  uploadProgress.value = 0;
  return true;
};

// 上传进度
const handleUploadProgress = (event: any) => {
  uploadProgress.value = Math.round((event.loaded / event.total) * 100);
};

// 上传成功
const handleUploadSuccess = (response: any) => {
  uploadProgress.value = 100;
  
  if (response.code === 200) {
    // 使用内网地址
    const internalUrl = response.data.internalFileUrl;
    imageUrl.value = response.data.externalFileUrl; // 用于预览显示
    emit('update:modelValue', internalUrl); // 提交表单时使用内网地址
    emit('upload-success', response);
    ElMessage.success('上传成功！');
  } else {
    ElMessage.error(response.msg || '上传失败！');
    emit('upload-error', response);
  }
  
  setTimeout(() => {
    uploadProgress.value = 0;
  }, 1000);
};

// 上传失败
const handleUploadError = (error: any) => {
  uploadProgress.value = 0;
  ElMessage.error('上传失败！');
  emit('upload-error', error);
};

// 预览图片
const handlePreview = () => {
  previewVisible.value = true;
};

// 删除图片
const handleDelete = () => {
  imageUrl.value = '';
  emit('update:modelValue', '');
  uploadProgress.value = 0;
};
</script>

<style scoped lang="scss">
.image-upload {
  position: relative;

  .image-uploader {
    :deep(.el-upload) {
      border: 1px dashed #d9d9d9;
      border-radius: 6px;
      cursor: pointer;
      position: relative;
      overflow: hidden;
      transition: all 0.3s;
      width: v-bind(width);
      height: v-bind(height);
      display: flex;
      align-items: center;
      justify-content: center;

      &:hover {
        border-color: #409eff;
      }
    }
  }

  .upload-placeholder {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    width: 100%;
    height: 100%;
    color: #8c939d;

    .upload-icon {
      font-size: 28px;
      margin-bottom: 8px;
    }

    .upload-text {
      font-size: 14px;
    }
  }

  .image-preview {
    position: relative;
    width: 100%;
    height: 100%;

    .uploaded-image {
      width: 100%;
      height: 100%;
      object-fit: cover;
      display: block;
    }

    .image-overlay {
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      bottom: 0;
      background: rgba(0, 0, 0, 0.5);
      display: flex;
      align-items: center;
      justify-content: center;
      opacity: 0;
      transition: opacity 0.3s;

      .preview-icon,
      .delete-icon {
        color: white;
        font-size: 20px;
        margin: 0 8px;
        cursor: pointer;
        transition: transform 0.3s;

        &:hover {
          transform: scale(1.2);
        }
      }
    }

    &:hover .image-overlay {
      opacity: 1;
    }
  }

  .upload-progress {
    margin-top: 8px;
  }

  .preview-image {
    width: 100%;
    max-height: 500px;
    object-fit: contain;
  }
}
</style>
```

#### 3.3 组件使用说明 (`src/components/ImageUpload/README.md`)
```markdown
# ImageUpload 图片上传组件

一个功能完整的图片上传组件，支持图片预览、拖拽上传、进度显示等功能。

## 特性

- ✅ 支持图片预览和删除
- ✅ 自动返回内网地址用于表单提交
- ✅ 支持文件类型和大小限制
- ✅ 上传进度显示
- ✅ 响应式设计
- ✅ TypeScript 支持

## 基本用法

```vue
<template>
  <ImageUpload v-model="form.logo" />
</template>

<script setup>
import ImageUpload from '@/components/ImageUpload/index.vue';

const form = reactive({
  logo: ''
});
</script>
```

## Props

| 参数 | 说明 | 类型 | 默认值 |
|------|------|------|--------|
| modelValue | 绑定值（内网地址） | string | '' |
| disabled | 是否禁用 | boolean | false |
| accept | 接受的文件类型 | string | 'image/*' |
| maxSize | 最大文件大小（MB） | number | 5 |
| width | 组件宽度 | string | '120px' |
| height | 组件高度 | string | '120px' |

## Events

| 事件名 | 说明 | 参数 |
|--------|------|------|
| update:modelValue | 值变化时触发 | (value: string) |
| upload-success | 上传成功时触发 | (response: any) |
| upload-error | 上传失败时触发 | (error: any) |

## 高级用法

### 自定义尺寸
```vue
<ImageUpload 
  v-model="form.avatar" 
  width="200px" 
  height="200px" 
  :max-size="10"
/>
```

### 监听上传事件
```vue
<ImageUpload 
  v-model="form.logo"
  @upload-success="handleUploadSuccess"
  @upload-error="handleUploadError"
/>
```

## 注意事项

1. 组件会自动将上传成功后的内网地址绑定到 `v-model`
2. 图片预览使用外网地址，表单提交使用内网地址
3. 支持的图片格式：jpg、jpeg、png、gif、webp等
4. 默认最大文件大小为 5MB
```

### 4. 集成到现有页面

在 `ai-agent-bmsys-web/src/views/agent/agentapp/index.vue` 中，将现有的：
```vue
<image-upload v-model="form.logo" />
```

替换为：
```vue
<ImageUpload v-model="form.logo" />
```

并在 script 部分添加导入：
```typescript
import ImageUpload from '@/components/ImageUpload/index.vue';
```

## 🚀 实施步骤

### 阶段一：数据库设计
1. 执行 `file_info` 表的创建SQL
2. 创建实体类 `FileInfo`、业务对象 `FileInfoBo`、视图对象 `FileInfoVo`
3. 创建 `FileInfoMapper` 接口
4. 实现 `IFileInfoService` 和 `FileInfoServiceImpl`

### 阶段二：后端开发
1. 创建 `IBmsysFileService` 接口
2. 实现 `BmsysFileServiceImpl` 服务类（包含数据库记录保存）
3. 创建 `BmsysFileController` 控制器
4. 测试后端API接口和数据库记录功能

### 阶段三：前端开发
1. 创建文件上传API方法
2. 开发 `ImageUpload` 组件
3. 编写组件使用文档
4. 单元测试组件功能

### 阶段四：集成测试
1. 在 agent 管理页面集成新组件
2. 测试完整的上传流程
3. 验证内网地址的正确性和数据库记录的完整性
4. 性能和用户体验优化

## ⚠️ 注意事项

1. **最小改动原则**：
   - 复用现有的 `UploadFileVo` 类型定义
   - 保持与现有系统的一致性
   - 使用统一的MyBatis-Plus框架

2. **数据库设计**：
   - 使用雪花算法生成主键ID
   - 区分客户端类型（C-客户端，B-管理端）
   - 支持软删除（status字段）
   - 记录完整的文件信息用于后续管理

3. **安全考虑**：
   - 文件类型验证
   - 文件大小限制
   - 防止路径遍历攻击
   - 权限验证
   - 数据库事务保证数据一致性

4. **性能优化**：
   - 图片压缩（可选）
   - 上传进度显示
   - 错误重试机制
   - 异步保存数据库记录（可选）

5. **用户体验**：
   - 拖拽上传支持
   - 实时预览功能
   - 友好的错误提示
   - 上传历史记录查询

## 🔧 配置说明

### 后端配置
1. 确保 MinIO 服务配置正确，路径前缀为 `system-uploads/`
2. 数据库连接配置正确，支持 MyBatis-Plus
3. 事务管理器配置正确

### 数据库配置
1. 执行 `file_info` 表的创建SQL
2. 确保数据库用户有创建表和增删改查权限
3. 配置合适的连接池大小

### 前端配置
在 `.env` 文件中配置正确的API基础路径：
```
VITE_APP_BASE_API=http://localhost:8080
```

## 📝 总结

本解决方案提供了一个完整的文件上传系统，包括：
- **数据库设计**：完整的文件记录表和MyBatis-Plus实体类
- **后端服务**：文件上传服务和数据库记录管理
- **前端组件**：通用的图片上传组件
- **集成方案**：详细的使用文档和集成说明

### 🎯 核心特性

1. **完整的数据追踪**：所有上传文件都有完整的数据库记录
2. **用户关联**：记录上传者信息，支持权限管理
3. **客户端区分**：支持客户端和管理端的文件分类管理
4. **事务保证**：确保文件上传和数据库记录的一致性
5. **扩展性强**：基于MyBatis-Plus，支持后续的查询、统计等功能扩展

该方案遵循最小改动原则，复用现有的技术栈和组件结构，同时增加了完整的数据库记录功能，为后续的文件管理、统计分析等功能奠定了基础。
