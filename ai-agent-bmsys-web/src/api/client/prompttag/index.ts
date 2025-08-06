import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PrompttagVO, PrompttagForm, PrompttagQuery } from '@/api/client/prompttag/types';

/**
 * 查询提示词标签管理列表
 * @param query
 * @returns {*}
 */

export const listPrompttag = (query?: PrompttagQuery): AxiosPromise<PrompttagVO[]> => {
  return request({
    url: '/client/prompttag/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询所有提示词标签管理列表
 * @param query
 * @returns {*}
 */

export const listAllPrompttag = (): AxiosPromise<PrompttagVO[]> => {
  return request({
    url: '/client/prompttag/list/all',
    method: 'get'
  });
};

/**
 * 查询提示词标签管理详细
 * @param id
 */
export const getPrompttag = (id: string | number): AxiosPromise<PrompttagVO> => {
  return request({
    url: '/client/prompttag/' + id,
    method: 'get'
  });
};

/**
 * 新增提示词标签管理
 * @param data
 */
export const addPrompttag = (data: PrompttagForm) => {
  return request({
    url: '/client/prompttag',
    method: 'post',
    data: data
  });
};

/**
 * 修改提示词标签管理
 * @param data
 */
export const updatePrompttag = (data: PrompttagForm) => {
  return request({
    url: '/client/prompttag',
    method: 'put',
    data: data
  });
};

/**
 * 删除提示词标签管理
 * @param id
 */
export const delPrompttag = (id: string | number | Array<string | number>) => {
  return request({
    url: '/client/prompttag/' + id,
    method: 'delete'
  });
};
