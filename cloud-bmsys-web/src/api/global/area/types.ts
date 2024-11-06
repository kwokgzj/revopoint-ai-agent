export interface AreaVO {
  /**
   * ID
   */
  id: string | number;

  /**
   * 地区码
   */
  areaCode: string;

  /**
   * 名称
   */
  areaName: string;

  /**
   * 中文名称
   */
  areaCnName: string;

  /**
   * 排序
   */
  sort: number;

  /**
   * 语言
   */
  locale: string;

}

export interface AreaForm extends BaseEntity {
  /**
   * 地区码
   */
  areaCode?: string;

  /**
   * 名称
   */
  areaName?: string;

  /**
   * 中文名称
   */
  areaCnName?: string;

  /**
   * 排序
   */
  sort?: number;

  /**
   * 语言
   */
  locale?: string;

}

export interface AreaQuery extends PageQuery {

  /**
   * 地区码
   */
  areaCode?: string;

  /**
   * 名称
   */
  areaName?: string;

  /**
   * 中文名称
   */
  areaCnName?: string;

  /**
   * 排序
   */
  sort?: number;

  /**
   * 语言
   */
  locale?: string;

    /**
     * 日期范围参数
     */
    params?: any;
}



