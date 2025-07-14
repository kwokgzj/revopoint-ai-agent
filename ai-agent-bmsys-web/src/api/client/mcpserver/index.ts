import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { McpserverVO, McpserverForm, McpserverQuery } from '@/api/client/mcpserver/types';

/**
 * 查询MCP Server列表
 * @param query
 * @returns {*}
 */

export const listMcpserver = (query?: McpserverQuery): AxiosPromise<McpserverVO[]> => {
  return request({
    url: '/client/mcpserver/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询MCP Server详细
 * @param id
 */
export const getMcpserver = (id: string | number): AxiosPromise<McpserverVO> => {
  return request({
    url: '/client/mcpserver/' + id,
    method: 'get'
  });
};

/**
 * 新增MCP Server
 * @param data
 */
export const addMcpserver = (data: McpserverForm) => {
  return request({
    url: '/client/mcpserver',
    method: 'post',
    data: data
  });
};

/**
 * 修改MCP Server
 * @param data
 */
export const updateMcpserver = (data: McpserverForm) => {
  return request({
    url: '/client/mcpserver',
    method: 'put',
    data: data
  });
};

/**
 * 删除MCP Server
 * @param id
 */
export const delMcpserver = (id: string | number | Array<string | number>) => {
  return request({
    url: '/client/mcpserver/' + id,
    method: 'delete'
  });
};
