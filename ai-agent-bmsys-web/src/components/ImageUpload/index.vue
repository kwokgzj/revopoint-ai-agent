<template>
  <div class="image-upload">
    <el-upload ref="uploadRef" :action="uploadUrl" :headers="headers" :before-upload="handleBeforeUpload"
      :on-success="handleUploadSuccess" :on-error="handleUploadError" :on-progress="handleUploadProgress"
      :show-file-list="false" :accept="accept" :disabled="disabled" class="image-uploader">
      <div v-if="!imageUrl" class="upload-placeholder">
        <el-icon class="upload-icon">
          <Plus />
        </el-icon>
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
    <el-progress v-if="uploadProgress > 0 && uploadProgress < 100" :percentage="uploadProgress"
      class="upload-progress" />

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
import { globalHeaders } from '@/utils/request';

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
const headers = computed(() => globalHeaders());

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
