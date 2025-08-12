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


