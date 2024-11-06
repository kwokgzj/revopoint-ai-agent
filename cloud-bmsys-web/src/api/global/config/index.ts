import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ConfigVO, ConfigForm, ConfigQuery } from '@/api/global/config/types';

/**
 * 查询全局配置列表
 * @param query
 * @returns {*}
 */

export const listConfig = (query?: ConfigQuery): AxiosPromise<ConfigVO[]> => {
  return request({
    url: '/global/config/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询全局配置详细
 * @param id
 */
export const getConfig = (id: string | number): AxiosPromise<ConfigVO> => {
  return request({
    url: '/global/config/' + id,
    method: 'get'
  });
};

/**
 * 新增全局配置
 * @param data
 */
export const addConfig = (data: ConfigForm) => {
  return request({
    url: '/global/config',
    method: 'post',
    data: data
  });
};

/**
 * 修改全局配置
 * @param data
 */
export const updateConfig = (data: ConfigForm) => {
  return request({
    url: '/global/config',
    method: 'put',
    data: data
  });
};

/**
 * 删除全局配置
 * @param id
 */
export const delConfig = (id: string | number | Array<string | number>) => {
  return request({
    url: '/global/config/' + id,
    method: 'delete'
  });
};
