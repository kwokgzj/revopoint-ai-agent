import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AgentVO, AgentForm, AgentQuery, Workspace } from '@/api/system/agent/types';

/**
 * 查询智能体APP列表
 * @param query
 * @returns {*}
 */

export const listAgent = (query?: AgentQuery): AxiosPromise<AgentVO[]> => {
  return request({
    url: '/system/agent-dify/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询智能体APP详细
 * @param id
 */
export const getAgent = (id: string | number): AxiosPromise<AgentVO> => {
  return request({
    url: '/system/agent-dify/info/' + id,
    method: 'get'
  });
};

/**
 * 新增智能体APP
 * @param data
 */
export const addAgent = (data: AgentForm) => {
  return request({
    url: '/system/agent-dify',
    method: 'post',
    data: data
  });
};

/**
 * 修改智能体APP
 * @param data
 */
export const updateAgent = (data: AgentForm) => {
  return request({
    url: '/system/agent-dify',
    method: 'put',
    data: data
  });
};

/**
 * 删除智能体APP
 * @param id
 */
export const delAgent = (id: string | number | Array<string | number>) => {
  return request({
    url: '/system/agent-dify/' + id,
    method: 'delete'
  });
};

/**
 * 查询工作空间列表
 * @returns {*}
 */

export const listWorkspace = (): AxiosPromise<Workspace[]> => {
  return request({
    url: '/system/agent-dify/workspaces',
    method: 'get'
  });
};

/**
 * 同步工作空间下的智能体列表
 * @returns {*}
 */

export const syncApp = (workspace: string): AxiosPromise => {
  return request({
    url: '/system/agent-dify/sync?workspace=' + workspace,
    method: 'post'
  });
};

/**
 * 查询Dify应用的部门权限
 * @param appCode 应用编码
 */
export const queryDifyDepartmentPrivileges = (appCode: string): AxiosPromise<number[]> => {
  return request({
    url: `/system/agent-dify/departments/${appCode}`,
    method: 'get'
  });
};

/**
 * 查询Dify应用的个人权限
 * @param appCode 应用编码
 */
export const queryDifyPersonalPrivileges = (appCode: string): AxiosPromise<number[]> => {
  return request({
    url: `/system/agent-dify/users/${appCode}`,
    method: 'get'
  });
};

/**
 * 单个Dify应用授权
 * @param appCode 应用编码
 * @param departmentPrivileges 部门权限ID列表
 * @param personalPrivileges 个人权限ID列表
 */
export const updateDifyAuthorization = (appCode: string, departmentPrivileges?: number[], personalPrivileges?: number[]) => {
  const params = new URLSearchParams();
  if (departmentPrivileges && departmentPrivileges.length > 0) {
    departmentPrivileges.forEach((id) => params.append('departmentPrivileges', id.toString()));
  }
  if (personalPrivileges && personalPrivileges.length > 0) {
    personalPrivileges.forEach((id) => params.append('personalPrivileges', id.toString()));
  }
  params.append('appCode', appCode);
  params.append('appType', 'dify');

  return request({
    url: `/system/agent-dify/auth`,
    method: 'put',
    params: params
  });
};

/**
 * 批量授权智能体APP
 * @param data 包含智能体ID列表和权限列表
 */
export const batchAuthAgent = (data: any) => {
  return request({
    url: '/system/agent-dify/batch',
    method: 'put',
    data: data
  });
};
