export interface ModelVO {
  /**
   * 主键ID
   */
  id: string | number;

  /**
   * 模型名称（唯一标识），格式: 厂商-模型名-版本
   */
  name: string;

  /**
   * 模型显示名称
   */
  displayName: string;

  /**
   * 模型图标URL地址
   */
  icon: string;

  /**
   * 模型功能描述
   */
  description: string;

  /**
   * 上下文窗口大小（单位：tokens）
   */
  contextSize: number;

  /**
   * 模型类型: text/text2img/multimodal/embedding
   */
  type: string;
  abilities?: string;
  abilityList?: string[];

  sortOrder: number;
  status: string;

  /**
   * 创建时间
   */
  createdAt: string;

  /**
   * 更新时间
   */
  updatedAt: string;
}

export interface ModelForm extends BaseEntity {
  /**
   * 主键ID
   */
  id?: string | number;

  /**
   * 模型名称（唯一标识），格式: 厂商-模型名-版本
   */
  name?: string;

  /**
   * 模型显示名称
   */
  displayName?: string;

  /**
   * 模型图标URL地址
   */
  icon?: string;

  /**
   * 模型功能描述
   */
  description?: string;

  /**
   * 上下文窗口大小（单位：tokens）
   */
  contextSize?: number;

  /**
   * 模型类型
   */
  type?: string;
  abilities?: string;
  abilityList?: string[];

  sortOrder: number;
  status: string;

  /**
   * 创建时间
   */
  createdAt?: string;

  /**
   * 更新时间
   */
  updatedAt?: string;
}

export interface ModelQuery extends PageQuery {
  /**
   * 模型名称（唯一标识），格式: 厂商-模型名-版本
   */
  name?: string;

  /**
   * 模型显示名称
   */
  displayName?: string;

  /**
   * 模型图标URL地址
   */
  icon?: string;

  /**
   * 模型功能描述
   */
  description?: string;

  /**
   * 上下文窗口大小（单位：tokens）
   */
  contextSize?: number;

  /**
   * 模型类型: text/text2img/multimodal/embedding
   */
  type?: string;
  abilities?: string;
  abilityList?: string[];

  /**
   * 创建时间
   */
  createdAt?: string;

  /**
   * 更新时间
   */
  updatedAt?: string;

  /**
   * 日期范围参数
   */
  params?: any;
}
