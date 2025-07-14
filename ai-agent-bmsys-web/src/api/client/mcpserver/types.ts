export interface McpserverVO {
  /**
   * 主键ID，雪花算法生成
   */
  id: string | number;

  /**
   * 服务ID，权限控制与验证依赖此字段
   */
  name: string;

  /**
   * 服务名称
   */
  displayName: string;

  /**
   * logo图标地址
   */
  icon: string;

  /**
   * 短服务描述，Markdown格式
   */
  description: string;

  /**
   * 长描述，Markdown格式
   */
  longDescription: string;

  /**
   * 服务类型：stdio-本地，sse-SSE，streamableHttp-streamableHttp，dxt-DXT格式的离线包
   */
  type: string;

  /**
   * stdio专属命令：npx、uvx
   */
  command: string;

  /**
   * stdio专属服务包名，如jina-ai-mcp
   */
  packageName: string;

  /**
   * dxt专属服务包下载地址
   */
  packageUrl: string;

  /**
   * stdio专属命令参数，双竖线||分割
   */
  commandArgs: string;

  /**
   * http方式专属mcp服务地址
   */
  baseUrl: string;

  /**
   * 版本号
   */
  version: string;

  /**
   * 平台系统：universal、windows、darwin、linux
   */
  platformOs: string;

  /**
   * 平台架构：universal、x86_64、aarch64、i686
   */
  platformArch: string;

  /**
   * 状态：N-正常，D-禁用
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

export interface McpserverForm extends BaseEntity {
  /**
   * 主键ID，雪花算法生成
   */
  id?: string | number;

  /**
   * 服务ID，权限控制与验证依赖此字段
   */
  name?: string;

  /**
   * 服务名称
   */
  displayName?: string;

  /**
   * logo图标地址
   */
  icon?: string;

  /**
   * 短服务描述，Markdown格式
   */
  description?: string;

  /**
   * 长描述，Markdown格式
   */
  longDescription?: string;

  /**
   * 服务类型：stdio-本地，sse-SSE，streamableHttp-streamableHttp，dxt-DXT格式的离线包
   */
  type?: string;

  /**
   * stdio专属命令：npx、uvx
   */
  command?: string;

  /**
   * stdio专属服务包名，如jina-ai-mcp
   */
  packageName?: string;

  /**
   * dxt专属服务包下载地址
   */
  packageUrl?: string;

  /**
   * stdio专属命令参数，双竖线||分割
   */
  commandArgs?: string;

  /**
   * http方式专属mcp服务地址
   */
  baseUrl?: string;

  /**
   * 版本号
   */
  version?: string;

  /**
   * 平台系统：universal、windows、darwin、linux
   */
  platformOs?: string;

  /**
   * 平台架构：universal、x86_64、aarch64、i686
   */
  platformArch?: string;

  /**
   * 状态：N-正常，D-禁用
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

export interface McpserverQuery extends PageQuery {

  /**
   * 主键ID，雪花算法生成
   */
  id?: string | number;

  /**
   * 服务ID，权限控制与验证依赖此字段
   */
  name?: string;

  /**
   * 服务名称
   */
  displayName?: string;

  /**
   * logo图标地址
   */
  icon?: string;

  /**
   * 短服务描述，Markdown格式
   */
  description?: string;

  /**
   * 长描述，Markdown格式
   */
  longDescription?: string;

  /**
   * 服务类型：stdio-本地，sse-SSE，streamableHttp-streamableHttp，dxt-DXT格式的离线包
   */
  type?: string;

  /**
   * stdio专属命令：npx、uvx
   */
  command?: string;

  /**
   * stdio专属服务包名，如jina-ai-mcp
   */
  packageName?: string;

  /**
   * dxt专属服务包下载地址
   */
  packageUrl?: string;

  /**
   * stdio专属命令参数，双竖线||分割
   */
  commandArgs?: string;

  /**
   * http方式专属mcp服务地址
   */
  baseUrl?: string;

  /**
   * 版本号
   */
  version?: string;

  /**
   * 平台系统：universal、windows、darwin、linux
   */
  platformOs?: string;

  /**
   * 平台架构：universal、x86_64、aarch64、i686
   */
  platformArch?: string;

  /**
   * 状态：N-正常，D-禁用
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



