export interface PrompttagVO {
  /**
   * 标签ID
   */
  id: string | number;

  /**
   * 标签名称
   */
  tagName: string;

  /**
   * 排序值，越小越靠前
   */
  sortOrder: number;

  /**
   * 状态，N-正常，D-禁用
   */
  status: string;

  /**
   * 创建时间
   */
  createTime: string;

  /**
   * 更新时间
   */
  updateTime: string;

}

export interface PrompttagForm extends BaseEntity {
  /**
   * 标签ID
   */
  id?: string | number;

  /**
   * 标签名称
   */
  tagName?: string;

  /**
   * 排序值，越小越靠前
   */
  sortOrder?: number;

  /**
   * 状态，N-正常，D-禁用
   */
  status?: string;

  /**
   * 创建时间
   */
  createTime?: string;

  /**
   * 更新时间
   */
  updateTime?: string;

}

export interface PrompttagQuery extends PageQuery {

  /**
   * 标签ID
   */
  id?: string | number;

  /**
   * 标签名称
   */
  tagName?: string;

  /**
   * 排序值，越小越靠前
   */
  sortOrder?: number;

  /**
   * 状态，N-正常，D-禁用
   */
  status?: string;

  /**
   * 创建时间
   */
  createTime?: string;

  /**
   * 更新时间
   */
  updateTime?: string;

    /**
     * 日期范围参数
     */
    params?: any;
}



