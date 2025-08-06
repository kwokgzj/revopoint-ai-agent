import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ModelVO, ModelForm, ModelQuery } from '@/api/client/model/types';

/**
 * 查询模型管理列表
 * @param query
 * @returns {*}
 */

export const listModel = (query?: ModelQuery): AxiosPromise<ModelVO[]> => {
  return request({
    url: '/client/models/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询模型管理列表全部
 * @returns {*}
 */

export const listModelAll = (): AxiosPromise<ModelVO[]> => {
  return request({
    url: '/client/models/list/all',
    method: 'get'
  });
};

/**
 * 查询模型管理详细
 * @param id
 */
export const getModel = (id: string | number): AxiosPromise<ModelVO> => {
  return request({
    url: '/client/models/' + id,
    method: 'get'
  });
};

/**
 * 新增模型管理
 * @param data
 */
export const addModel = (data: ModelForm) => {
  return request({
    url: '/client/models',
    method: 'post',
    data: data
  });
};

/**
 * 修改模型管理
 * @param data
 */
export const updateModel = (data: ModelForm) => {
  return request({
    url: '/client/models',
    method: 'put',
    data: data
  });
};

/**
 * 删除模型管理
 * @param id
 */
export const delModel = (id: string | number | Array<string | number>) => {
  return request({
    url: '/client/models/' + id,
    method: 'delete'
  });
};
