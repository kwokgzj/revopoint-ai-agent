import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { AreaVO, AreaForm, AreaQuery } from '@/api/global/area/types';

/**
 * 查询地区名称列表
 * @param query
 * @returns {*}
 */

export const listArea = (query?: AreaQuery): AxiosPromise<AreaVO[]> => {
  return request({
    url: '/global/area/list',
    method: 'get',
    params: query
  });
};


/**
 * 查询地区中文名称列表
 * @param query
 * @returns {*}
 */

export const listCNArea = (): AxiosPromise<AreaVO[]> => {
  return request({
    url: '/global/area/list-cn',
    method: 'get'
  });
};

/**
 * 查询地区名称详细
 * @param id
 */
export const getArea = (id: string | number): AxiosPromise<AreaVO> => {
  return request({
    url: '/global/area/' + id,
    method: 'get'
  });
};

/**
 * 新增地区名称
 * @param data
 */
export const addArea = (data: AreaForm) => {
  return request({
    url: '/global/area',
    method: 'post',
    data: data
  });
};

/**
 * 修改地区名称
 * @param data
 */
export const updateArea = (data: AreaForm) => {
  return request({
    url: '/global/area',
    method: 'put',
    data: data
  });
};

/**
 * 删除地区名称
 * @param id
 */
export const delArea = (id: string | number | Array<string | number>) => {
  return request({
    url: '/global/area/' + id,
    method: 'delete'
  });
};
