export interface AuthConfig {
  /** 实体名称，如：提示词、智能体 */
  entityName: string;
  /** 权限标识 */
  permission: string;
  /** 查询部门权限的API函数 */
  queryDeptPrivileges: (appCode: string) => Promise<any>;
  /** 查询个人权限的API函数 */
  queryUserPrivileges: (appCode: string) => Promise<any>;
  /** 单个授权的API函数 */
  updateAuth: (appCode: string, deptPrivileges: Array<string | number>, userPrivileges: Array<string | number>) => Promise<any>;
  /** 批量授权的API函数 */
  batchAuth: (data: any) => Promise<any>;
}

export interface AuthFormData {
  appCode: string;
  appTitle: string;
  departmentPrivileges: Array<string | number>;
  personalPrivileges: Array<string | number>;
}

export interface BatchAuthFormData {
  agentIds: Array<string | number>;
  departmentPrivileges: Array<string | number>;
  personalPrivileges: Array<string | number>;
}

export interface AuthDialogProps {
  visible: boolean;
  config: AuthConfig;
  entityName: string;
}

export interface AuthButtonsProps {
  permission: string;
  entityName: string;
  multiple: boolean;
  selectedIds: Array<string | number>;
}
