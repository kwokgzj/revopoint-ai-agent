export interface AgentappVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * APPID
   */
  appId: string | number;

  /**
   * APP秘钥
   */
  appSecret: string;

  /**
   * Jwt公钥
   */
  appJwtPubKey: string;

  /**
   * Jwt私钥
   */
  appJwtPrivKey: string;

  /**
   * 名称
   */
  title: string;

  /**
   * 描述
   */
  description: string;

  /**
   * 链接
   */
  url: string;

  /**
   * 类型：link-链接类型
   */
  type: string;

  /**
   * logo
   */
  logo: string;

  /**
   * 备注
   */
  remark: string;

  /**
   * 状态，N-正常，D-禁用
   */
  status: string;

  /**
   * token传递的参数名，默认client_token
   */
  tokenParamKey: string;

  /**
   * 创建日期
   */
  createTime: string;
}

export interface AgentappForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * APPID
   */
  appId?: string | number;

  /**
   * APP秘钥
   */
  appSecret?: string;

  /**
   * Jwt公钥
   */
  appJwtPubKey?: string;

  /**
   * Jwt私钥
   */
  appJwtPrivKey?: string;

  /**
   * 名称
   */
  title?: string;

  /**
   * 描述
   */
  description?: string;

  /**
   * 链接
   */
  url?: string;

  /**
   * 类型：link-链接类型
   */
  type?: string;

  /**
   * logo
   */
  logo?: string;

  /**
   * 备注
   */
  remark?: string;

  /**
   * 状态，N-正常，D-禁用
   */
  status?: string;

  /**
   * token传递的参数名，默认client_token
   */
  tokenParamKey?: string;

  /**
   * 创建日期
   */
  createTime?: string;

  departmentPrivileges?: [] | [string | number];
  personalPrivileges?: [] | [string | number];
}

export interface AgentappQuery extends PageQuery {
  /**
   * APPID
   */
  appId?: string | number;

  /**
   * APP秘钥
   */
  appSecret?: string;

  /**
   * Jwt公钥
   */
  appJwtPubKey?: string;

  /**
   * Jwt私钥
   */
  appJwtPrivKey?: string;

  /**
   * 名称
   */
  title?: string;

  /**
   * 描述
   */
  description?: string;

  /**
   * 链接
   */
  url?: string;

  /**
   * 类型：link-链接类型
   */
  type?: string;

  /**
   * logo
   */
  logo?: string;

  /**
   * 状态，N-正常，D-禁用
   */
  status?: string;

  /**
   * token传递的参数名，默认client_token
   */
  tokenParamKey?: string;

  /**
   * 创建日期
   */
  createTime?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
