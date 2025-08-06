import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { McpServerVO, McpServerForm, McpServerQuery } from '@/api/client/mcpserver/types';

/**
 * 查询MCP Server列表
 * @param query
 * @returns {*}
 */
export const listMcpServer = (query?: McpServerQuery): AxiosPromise<McpServerVO[]> => {
  return request({
    url: '/client/mcpserver/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询MCP Server列表
 * @param query
 * @returns {*}
 */
export const listMcpServerAll = (): AxiosPromise<McpServerVO[]> => {
  return request({
    url: '/client/mcpserver/list/all',
    method: 'get'
  });
};

/**
 * 查询MCP Server详细信息（包含权限信息）
 * @param id
 */
export const getMcpServer = (id: string | number): AxiosPromise<McpServerVO> => {
  return request({
    url: '/client/mcpserver/' + id,
    method: 'get'
  });
};

/**
 * 新增MCP Server
 * @param data
 */
export const addMcpServer = (data: McpServerForm) => {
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
export const updateMcpServer = (data: McpServerForm) => {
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
export const delMcpServer = (id: string | number | Array<string | number>) => {
  return request({
    url: '/client/mcpserver/' + id,
    method: 'delete'
  });
};

/**
 * 导出MCP Server列表
 * @param query
 */
export const exportMcpServer = (query: McpServerQuery) => {
  return request({
    url: '/client/mcpserver/export',
    method: 'post',
    data: query
  });
};

/**
 * 查询MCP Server的部门权限
 * @param serverId MCP Server ID
 */
export const queryMcpDepartmentPrivileges = (serverId: string): AxiosPromise<number[]> => {
  return request({
    url: `/client/mcpserver/departments/${serverId}`,
    method: 'get'
  });
};

/**
 * 查询MCP Server的个人权限
 * @param serverId MCP Server ID
 */
export const queryMcpPersonalPrivileges = (serverId: string): AxiosPromise<number[]> => {
  return request({
    url: `/client/mcpserver/users/${serverId}`,
    method: 'get'
  });
};

/**
 * 单个MCP Server授权
 * @param serverId MCP Server ID
 * @param departmentPrivileges 部门权限ID列表
 * @param personalPrivileges 个人权限ID列表
 */
export const updateMcpAuthorization = (serverId: string, departmentPrivileges?: number[], personalPrivileges?: number[]) => {
  const params = new URLSearchParams();
  if (departmentPrivileges && departmentPrivileges.length > 0) {
    departmentPrivileges.forEach((id) => params.append('departmentPrivileges', id.toString()));
  }
  if (personalPrivileges && personalPrivileges.length > 0) {
    personalPrivileges.forEach((id) => params.append('personalPrivileges', id.toString()));
  }
  params.append('appCode', serverId);
  params.append('appType', 'mcp');
  return request({
    url: `/client/mcpserver/auth`,
    method: 'put',
    params: params
  });
};

/**
 * 批量授权MCP Server
 * @param data 包含MCP Server ID列表和权限列表
 */
export const batchAuthMcpServer = (data: any) => {
  return request({
    url: '/client/mcpserver/batch',
    method: 'put',
    data: data
  });
};
