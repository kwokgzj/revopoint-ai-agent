import request from '@/utils/request';
import { globalHeaders } from '@/utils/request';

/**
 * 上传文件
 * @param file 文件表单数据
 * @returns 上传结果
 */
export function uploadFile(file: FormData) {
  return request({
    url: '/system/file/upload',
    method: 'post',
    data: file,
    headers: {
      'Content-Type': 'multipart/form-data',
      ...globalHeaders()
    }
  });
}
