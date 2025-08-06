export interface PromptVO {
  /**
   * 提示词ID，ID编号
   */
  id: string | number;

  /**
   * 提示词标题
   */
  title: string;

  /**
   * 描述
   */
  description: string;

  /**
   * 提示词内容
   */
  systemPrompt: string;

  /**
   * 推荐模型ID
   */
  model: string;

  /**
   * 推荐温度值
   */
  temperature: number;

  /**
   * topP参数
   */
  topP: number;

  /**
   * 频率惩罚
   */
  frequencyPenalty: number;

  /**
   * 存在惩罚
   */
  presencePenalty: number;

  /**
   * 是否开启联网搜索
   */
  searchMode: number;

  /**
   * mcp服务ID数组
   */
  mcpServers: string;

  /**
   * 排序，越小越靠前
   */
  sortOrder: number;

  /**
   * 状态，N-正常，D-禁用
   */
  status: string;

  /**
   * 标签ID数组
   */
  tags?: string[] | number[] | string;
}

export interface PromptForm extends BaseEntity {
  /**
   * 提示词ID，ID编号
   */
  id?: string | number;

  /**
   * 提示词标题
   */
  title?: string;

  /**
   * 描述
   */
  description?: string;

  /**
   * 提示词内容
   */
  systemPrompt?: string;

  /**
   * 推荐模型ID
   */
  model?: string;

  /**
   * 推荐温度值
   */
  temperature?: number;

  /**
   * topP参数
   */
  topP?: number;

  /**
   * 频率惩罚
   */
  frequencyPenalty?: number;

  /**
   * 存在惩罚
   */
  presencePenalty?: number;

  /**
   * 是否开启联网搜索
   */
  searchMode?: number;

  /**
   * mcp服务ID数组
   */
  mcpServers?: string;

  /**
   * 排序，越小越靠前
   */
  sortOrder?: number;

  /**
   * 状态，N-正常，D-禁用
   */
  status?: string;

  /**
   * 标签ID数组
   */
  tags?: string[] | number[];
}

export interface PromptQuery extends PageQuery {
  /**
   * 提示词标题
   */
  title?: string;

  /**
   * 描述
   */
  description?: string;

  /**
   * 提示词内容
   */
  systemPrompt?: string;

  /**
   * 推荐模型ID
   */
  model?: string;

  /**
   * 推荐温度值
   */
  temperature?: number;

  /**
   * topP参数
   */
  topP?: number;

  /**
   * 频率惩罚
   */
  frequencyPenalty?: number;

  /**
   * 存在惩罚
   */
  presencePenalty?: number;

  /**
   * 是否开启联网搜索
   */
  searchMode?: number;

  /**
   * mcp服务ID数组
   */
  mcpServers?: string;

  /**
   * 排序，越小越靠前
   */
  sortOrder?: number;

  /**
   * 状态，N-正常，D-禁用
   */
  status?: string;

  /**
   * 日期范围参数
   */
  params?: any;

  /**
   * 标签ID数组
   */
  tags?: string[] | number[];
}
