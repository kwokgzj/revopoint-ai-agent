export interface InfoVO {
  /**
   * 内部ID
   */
  id: string | number;

  /**
   * 用户ID
   */
  userId: string | number;

  /**
   * 邮箱
   */
  email: string;

  /**
   * 所在地区
   */
  areaCode: string;

  /**
   * 地区名称
   */
  areaName: string;

  /**
   * 用户状态
   */
  userStatus: string;

  /**
   * 注册时间
   */
  registerTime: string;

  /**
   * 数据地区
   */
  dzone: string;
}

export interface InfoForm extends BaseEntity {
  /**
   * 邮箱
   */
  userId?: string;
  /**
   * 邮箱
   */
  email?: string;

  /**
   * 所在地区
   */
  areaCode?: string;

  /**
   * 用户状态
   */
  userStatus?: string;

  /**
   * 注册时间
   */
  registerTime?: string;

  /**
   * 数据地区
   */
  dzone?: string;
}

export interface InfoQuery extends PageQuery {
  /**
   * 内部ID
   */
  id?: string | number;

  /**
   * 用户ID
   */
  userId?: string | number;

  /**
   * 邮箱
   */
  email?: string;

  /**
   * 所在地区
   */
  areaCode?: string;

  /**
   * 用户状态
   */
  userStatus?: string;

  /**
   * 注册时间
   */
  registerTime?: string;

  /**
   * 数据地区
   */
  dzone?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
