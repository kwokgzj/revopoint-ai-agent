export interface ConfigVO {
  /**
   * 配置键名
   */
  configKey: string;

  /**
   * 配置内容
   */
  configValue: string;

  /**
   * 配置说明
   */
  description: string;

}

export interface ConfigForm extends BaseEntity {
  /**
   * 配置键名
   */
  configKey?: string;

  /**
   * 配置内容
   */
  configValue?: string;

  /**
   * 配置说明
   */
  description?: string;

}

export interface ConfigQuery extends PageQuery {

  /**
   * 配置键名
   */
  configKey?: string;

  /**
   * 配置内容
   */
  configValue?: string;

  /**
   * 配置说明
   */
  description?: string;

    /**
     * 日期范围参数
     */
    params?: any;
}



