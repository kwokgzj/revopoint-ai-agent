import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { LogVO, LogForm, LogQuery } from '@/api/user/log/types';

/**
 * 查询用户日志列表
 * @param query
 * @returns {*}
 */

export const listLog = (query?: LogQuery): AxiosPromise<LogVO[]> => {
  return request({
    url: '/user/log/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询用户日志详细
 * @param id
 */
export const getLog = (id: string | number): AxiosPromise<LogVO> => {
  return request({
    url: '/user/log/' + id,
    method: 'get'
  });
};

/**
 * 新增用户日志
 * @param data
 */
export const addLog = (data: LogForm) => {
  return request({
    url: '/user/log',
    method: 'post',
    data: data
  });
};

/**
 * 修改用户日志
 * @param data
 */
export const updateLog = (data: LogForm) => {
  return request({
    url: '/user/log',
    method: 'put',
    data: data
  });
};

/**
 * 删除用户日志
 * @param id
 */
export const delLog = (id: string | number | Array<string | number>) => {
  return request({
    url: '/user/log/' + id,
    method: 'delete'
  });
};
