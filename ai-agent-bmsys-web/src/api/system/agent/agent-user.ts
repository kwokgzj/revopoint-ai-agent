// 用户使用agent时的接口
import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AgentVO, AgentForm, AgentQuery, Workspace } from '@/api/system/agent/types';

/**
 * 查询智能体APP列表
 * @returns {*}
 */

export const getDifyUserAvailableAgents = (): AxiosPromise<AgentVO[]> => {
  return request({
    url: '/system/dify-agent/list',
    method: 'get'
  });
};

/**
 * 获取智能体对话的URL和秘钥
 * @param appcode 应用appcode
 * @returns {*}
 */

export const getDifyChatUrlAndSecret = (appcode: string): AxiosPromise<string> => {
  return request({
    url: '/system/dify-agent/chat/' + appcode,
    method: 'get'
  });
};

/**
 * 查询智能体APP列表
 * @returns {*}
 */

export const getUserAvailableAgents = (): AxiosPromise<AgentVO[]> => {
  return request({
    url: '/system/agent-app/list',
    method: 'get'
  });
};

/**
 * 获取智能体对话的URL和秘钥
 * @param appcode 应用appcode
 * @returns {*}
 */

export const getChatUrlAndSecret = (appcode: string): AxiosPromise<string> => {
  return request({
    url: '/system/agent-app/chat/' + appcode,
    method: 'get'
  });
};
