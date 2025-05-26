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
