import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AgentappVO, AgentappForm, AgentappQuery } from '@/api/system/agentapp/types';

/**
 * 查询通用智能体APP列表
 * @param query
 * @returns {*}
 */

export const listAgentapp = (query?: AgentappQuery): AxiosPromise<AgentappVO[]> => {
  return request({
    url: '/system/agentapp/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询通用智能体APP详细
 * @param id
 */
export const getAgentapp = (id: string | number): AxiosPromise<AgentappVO> => {
  return request({
    url: '/system/agentapp/' + id,
    method: 'get'
  });
};

/**
 * 新增通用智能体APP
 * @param data
 */
export const addAgentapp = (data: AgentappForm) => {
  return request({
    url: '/system/agentapp',
    method: 'post',
    data: data
  });
};

/**
 * 修改通用智能体APP
 * @param data
 */
export const updateAgentapp = (data: AgentappForm) => {
  return request({
    url: '/system/agentapp',
    method: 'put',
    data: data
  });
};

/**
 * 删除通用智能体APP
 * @param id
 */
export const delAgentapp = (id: string | number | Array<string | number>) => {
  return request({
    url: '/system/agentapp/' + id,
    method: 'delete'
  });
};

/**
 * 生成Jwt密钥对
 * @returns
 */
export const generateJwtKeyPair = (): AxiosPromise<{ 'publicKey': string; 'privateKey': string }> => {
  return request({
    url: '/system/agentapp/jwt-key-pair',
    method: 'get'
  });
};

/**
 * 批量授权智能体APP
 * @param data 包含智能体ID列表和权限列表
 */
export const batchAuthAgent = (data: any) => {
  return request({
    url: '/system/agentapp/batch',
    method: 'put',
    data: data
  });
};
