export interface AgentVO {
  /**
   * 智能体ID
   */
  id: number;

  /**
   * logo
   * */
  logo?: string;

  /**
   * 智能体ID
   */
  appId?: string | number;
  /**
   * 聊天页面Code
   */
  appCode: string;

  /**
   * 智能体名称
   */
  title: string;

  /**
   * 智能体描述
   */
  description: string;

  /**
   * 智能体类型
   */
  mode: string;

  /**
   * 智能体状态，N-正常，D-禁用
   */
  status: string;

  /**
   * 创建时间
   */
  createTime: string;

  /**
   * 更新时间
   */
  updatedTime: string;

  /**
   * 部门权限列表
   */
  departmentPrivileges: number[];

  /**
   * 用户权限列表
   */
  personalPrivileges: number[];
}

export interface AgentForm extends BaseEntity {
  /**
   * 智能体ID
   */
  id: number;
  /**
   * 智能体ID
   */
  appId?: string | number;

  /**
   * 聊天页面Code
   */
  appCode?: string;

  /**
   * 工作空间ID
   */
  workspace?: string;

  /**
   * 智能体名称
   */
  title?: string;

  /**
   * 智能体描述
   */
  description?: string;

  /**
   * 智能体状态，N-正常，D-禁用
   */
  status?: string;

  /**
   * 创建时间
   */
  createTime?: string;

  /**
   * 更新时间
   */
  updatedTime?: string;

  /**
   * 部门权限列表
   */
  departmentPrivileges: number[];

  /**
   * 用户权限列表
   */
  personalPrivileges: number[];
}

export interface AgentQuery extends PageQuery {
  /**
   * 聊天页面Code
   */
  appCode?: string;

  /**
   * 工作空间ID
   */
  workspace?: string;

  /**
   * 智能体名称
   */
  title?: string;

  /**
   * 智能体描述
   */
  description?: string;

  /**
   * 智能体状态，N-正常，D-禁用
   */
  status?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}

/**
 * dify工作空间信息
 * 工作区实体类，表示一个用户工作空间
 * 对应JSON数据结构中的workspaces数组元素
 */
export interface Workspace {
  /**
   * 工作区唯一标识符
   * 对应JSON字段: id (示例值: "8a215a80-1044-41f3-958d-eb05d1fd0152")
   */
  id: string;

  /**
   * 工作区名称
   * 对应JSON字段: name (示例值: "zhangjian's Workspace")
   */
  name: string;

  /**
   * 工作区套餐计划类型
   * 可能值: "basic"(基础版), "pro"(专业版), "enterprise"(企业版)等
   * 对应JSON字段: plan (示例值: "basic")
   */
  plan: 'basic' | 'pro' | 'enterprise' | string;

  /**
   * 工作区状态
   * 可能值: "normal"(正常), "disabled"(已禁用), "expired"(已过期)等
   * 对应JSON字段: status (示例值: "normal")
   */
  status: 'normal' | 'disabled' | 'expired' | string;

  /**
   * 工作区创建时间戳(Unix时间戳，单位秒)
   * 对应JSON字段: created_at (示例值: 1741399934)
   * 注意: JSON中使用下划线命名，TypeScript字段可以使用任意命名
   */
  createdAt: number;

  /**
   * 标识是否为当前使用的工作区
   * 对应JSON字段: current (示例值: true)
   */
  current: boolean;
}

// 批量授权表单数据类型
export interface BatchAuthForm {
  agentIds: Array<string | number>; // 智能体ID列表
  departmentPrivileges: Array<string | number>; // 部门权限ID列表
  personalPrivileges: Array<string | number>; // 个人权限ID列表
}
