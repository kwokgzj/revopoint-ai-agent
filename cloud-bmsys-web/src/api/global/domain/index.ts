import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DomainVO, DomainForm, DomainQuery } from '@/api/global/domain/types';

/**
 * 查询地区域名对应列表
 * @param query
 * @returns {*}
 */

export const listDomain = (query?: DomainQuery): AxiosPromise<DomainVO[]> => {
  return request({
    url: '/global/domain/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询地区域名对应详细
 * @param areaCode
 */
export const getDomain = (areaCode: string | number): AxiosPromise<DomainVO> => {
  return request({
    url: '/global/domain/' + areaCode,
    method: 'get'
  });
};

/**
 * 新增地区域名对应
 * @param data
 */
export const addDomain = (data: DomainForm) => {
  return request({
    url: '/global/domain',
    method: 'post',
    data: data
  });
};

/**
 * 修改地区域名对应
 * @param data
 */
export const updateDomain = (data: DomainForm) => {
  return request({
    url: '/global/domain',
    method: 'put',
    data: data
  });
};

/**
 * 删除地区域名对应
 * @param areaCode
 */
export const delDomain = (areaCode: string | number | Array<string | number>) => {
  return request({
    url: '/global/domain/' + areaCode,
    method: 'delete'
  });
};
