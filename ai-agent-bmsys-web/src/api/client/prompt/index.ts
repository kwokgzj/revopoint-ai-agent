import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PromptVO, PromptForm, PromptQuery } from '@/api/client/prompt/types';

/**
 * 查询提示词模版列表
 * @param query
 * @returns {*}
 */

export const listPrompt = (query?: PromptQuery): AxiosPromise<PromptVO[]> => {
  return request({
    url: '/client/prompt/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询提示词模版详细
 * @param id
 */
export const getPrompt = (id: string | number): AxiosPromise<PromptVO> => {
  return request({
    url: '/client/prompt/' + id,
    method: 'get'
  });
};

/**
 * 新增提示词模版
 * @param data
 */
export const addPrompt = (data: PromptForm) => {
  return request({
    url: '/client/prompt',
    method: 'post',
    data: data
  });
};

/**
 * 修改提示词模版
 * @param data
 */
export const updatePrompt = (data: PromptForm) => {
  return request({
    url: '/client/prompt',
    method: 'put',
    data: data
  });
};

/**
 * 删除提示词模版
 * @param id
 */
export const delPrompt = (id: string | number | Array<string | number>) => {
  return request({
    url: '/client/prompt/' + id,
    method: 'delete'
  });
};

/**
 * 查询提示词的部门权限
 * @param appCode 应用编码
 * @returns 部门权限ID列表
 */
export const queryPromptDepartmentPrivileges = (appCode: string) => {
  return request({
    url: `/client/prompt/departments/${appCode}`,
    method: 'get'
  });
};

/**
 * 查询提示词的个人权限
 * @param appCode 应用编码
 * @returns 个人权限ID列表
 */
export const queryPromptPersonalPrivileges = (appCode: string) => {
  return request({
    url: `/client/prompt/users/${appCode}`,
    method: 'get'
  });
};

/**
 * 单个提示词授权
 * @param appCode 应用编码
 * @param departmentPrivileges 部门权限ID列表
 * @param personalPrivileges 个人权限ID列表
 */
export const updatePromptAuthorization = (appCode: string, departmentPrivileges: Array<string | number>, personalPrivileges: Array<string | number>) => {
  const params = new URLSearchParams();
  if (departmentPrivileges && departmentPrivileges.length > 0) {
    departmentPrivileges.forEach((id) => params.append('departmentPrivileges', id.toString()));
  }
  if (personalPrivileges && personalPrivileges.length > 0) {
    personalPrivileges.forEach((id) => params.append('personalPrivileges', id.toString()));
  }
  params.append('appCode', appCode);

  return request({
    url: `/client/prompt/auth`,
    method: 'put',
    params: params
  });
};

/**
 * 批量授权提示词
 * @param data 包含提示词ID列表和权限列表
 */
export const batchAuthPrompt = (data: any) => {
  return request({
    url: '/client/prompt/batch',
    method: 'put',
    data: data
  });
};
