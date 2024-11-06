export interface DomainVO {
  /**
   * 地区码
   */
  areaCode: string;

  /**
   * 域名
   */
  domain: string;

  /**
   * 数据源所在地
   */
  dzone: string;

}

export interface DomainForm extends BaseEntity {
  /**
   * 地区码
   */
  areaCode?: string;

  /**
   * 域名
   */
  domain?: string;

  /**
   * 数据源所在地
   */
  dzone?: string;

}

export interface DomainQuery extends PageQuery {
    /**
   * 地区码
   */
  areaCode?: string;

  /**
   * 域名
   */
  domain?: string;

  /**
   * 数据源所在地
   */
  dzone?: string;

    /**
     * 日期范围参数
     */
    params?: any;
}



