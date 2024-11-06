export interface LogVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 用户ID
   */
  uid: string | number;

  /**
   * 类型
   */
  actType: string;

  /**
   * 描述
   */
  actDesc: string;

  /**
   * 操作IP
   */
  ip: string;

  /**
   * 地区
   */
  ipArea: string;

  /**
   * OS
   */
  osType: string;

  /**
   * OS版本
   */
  osVersion: string;

  /**
   * 软件
   */
  software: string;

  /**
   * 软件版本
   */
  softwareVersion: string;

  /**
   * 操作时间
   */
  createTime: string;

  /**
   * 数据地区
   */
  dzone: string;

}

export interface LogForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 用户ID
   */
  uid?: string | number;

  /**
   * 类型
   */
  actType?: string;

  /**
   * 描述
   */
  actDesc?: string;

  /**
   * 操作IP
   */
  ip?: string;

  /**
   * 地区
   */
  ipArea?: string;

  /**
   * OS
   */
  osType?: string;

  /**
   * OS版本
   */
  osVersion?: string;

  /**
   * 软件
   */
  software?: string;

  /**
   * 软件版本
   */
  softwareVersion?: string;

  /**
   * 操作时间
   */
  createTime?: string;

  /**
   * 数据地区
   */
  dzone?: string;

}

export interface LogQuery extends PageQuery {

  /**
   * 用户ID
   */
  uid?: string | number;

  /**
   * 类型
   */
  actType?: string;

  /**
   * 描述
   */
  actDesc?: string;

  /**
   * 操作IP
   */
  ip?: string;

  /**
   * 地区
   */
  ipArea?: string;

  /**
   * OS
   */
  osType?: string;

  /**
   * OS版本
   */
  osVersion?: string;

  /**
   * 软件
   */
  software?: string;

  /**
   * 软件版本
   */
  softwareVersion?: string;

  /**
   * 操作时间
   */
  createTime?: string;

  /**
   * 数据地区
   */
  dzone?: string;

    /**
     * 日期范围参数
     */
    params?: any;
}



