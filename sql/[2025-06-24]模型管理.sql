DROP TABLE IF EXISTS `llm_model`;
CREATE TABLE `llm_model` (
 `id` BIGINT NOT NULL COMMENT '主键ID',
 `name` VARCHAR(64) NOT NULL COMMENT '模型名称（唯一标识），格式: 厂商-模型名-版本',
 `display_name` VARCHAR(64) NOT NULL DEFAULT '' COMMENT '模型显示名称',
 `icon` VARCHAR(255) DEFAULT '' COMMENT '模型图标URL地址',
 `description` VARCHAR(512) DEFAULT '' COMMENT '模型功能描述',
 `context_size` INT UNSIGNED COMMENT '上下文窗口大小（单位：tokens）',
 `type` VARCHAR(100) NOT NULL DEFAULT 'chat' COMMENT '模型类型: chat-聊天模型，embeddings-嵌入模型,speech-文转语音输出,reranker-重排序',
 `abilities` VARCHAR(100) COMMENT '模型能力列表: functionCall-方法调用,reasoning-推理模型,vision-视觉模型  多个以,分隔',
 `sort_order` int DEFAULT '100' COMMENT '排序号，越小越靠前',
 `status` varchar(1) DEFAULT 'N' COMMENT '状态，N-正常，D-禁用',
 `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
 `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
 PRIMARY KEY (`id`),
 UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='大模型信息表';

INSERT INTO `model`
(`id`, `name`, `display_name`, `icon`, `description`, `context_size`, `type`,`abilities`)
VALUES
    (1, 'deepseek-r1', 'deepseek-r1', 'https://avatars.githubusercontent.com/u/148330874?s=48&v=4', '专注于高级推理任务，强化在数学、代码生成和逻辑推理领域的性能。通过大规模强化学习（RL）和冷启动技术，R1在无需大量监督微调（SFT）的情况下，实现了与OpenAI o1系列相当的推理能力', 131072, 'chat','reasoning,functionCall'),
    (2, 'deepseek-v3', 'deepseek-r1', 'https://avatars.githubusercontent.com/u/49628935', '通用的自然语言处理模型，采用混合专家（MoE）架构，主要面向自然语言处理（NLP）任务，旨在提供高效、可扩展的解决方案。其优势在于高效的多模态处理能力（文本、图像、音频、视频）和较低的训练成本', 131072, 'chat','functionCall'),
    (3, 'claude-3-7-sonnet-latest', 'claude-3-7-sonnet-latest', 'https://claude-zh.com/img/whyus.png', 'Claude 3.7 Sonnet 是业界首个支持双重输出模式的大模型，既支持标准输出模式，也支持深度推理模式。其中，深度推理模式被称为 Claude 3.7 Sonnet with 64K extended thinking，最多支持 128K 长度的输出。这一特性使得模型在处理复杂问题时，能够提供更加详细的推理过程，帮助用户更好地理解模型的思考逻辑。', 131072, 'chat','reasoning,functionCall,vision');



-- 主菜单
INSERT INTO sys_menu (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query_param`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_dept`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (1937809650359001090, '客户端管理', 0, 50, '/client-manage', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'category', NULL, NULL, '2025-06-25 17:46:38', NULL, '2025-06-25 17:46:38', '');


-- 菜单 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1937082211511316481, '模型管理', '1937809650359001090', '1', 'model', 'system/model/index', 1, 0, 'C', '0', '0', 'system:model:list', 'model', 103, 1, sysdate(), null, null, '模型管理菜单');

-- 按钮 SQL
insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1937082211511316482, '模型管理查询', 1937082211511316481, '1',  '#', '', 1, 0, 'F', '0', '0', 'system:model:query',        '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1937082211511316483, '模型管理新增', 1937082211511316481, '2',  '#', '', 1, 0, 'F', '0', '0', 'system:model:add',          '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1937082211511316484, '模型管理修改', 1937082211511316481, '3',  '#', '', 1, 0, 'F', '0', '0', 'system:model:edit',         '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1937082211511316485, '模型管理删除', 1937082211511316481, '4',  '#', '', 1, 0, 'F', '0', '0', 'system:model:remove',       '#', 103, 1, sysdate(), null, null, '');

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark)
values(1937082211511316486, '模型管理导出', 1937082211511316481, '5',  '#', '', 1, 0, 'F', '0', '0', 'system:model:export',       '#', 103, 1, sysdate(), null, null, '');


-- 全局配置
INSERT INTO `sys_config` VALUES (1937415704439283712, '000000', 'AI大模型默认API密钥', 'sys.model.apiKey', 'sk-mhmQr61vyBQO7CZw7cBeF4CdD693472bA12aA5A375D845B4', 'Y', 103, 1, sysdate(), null, null, '');
INSERT INTO `sys_config` VALUES (1937415783917076480, '000000', 'AI大模型默认API地址', 'sys.model.baseUrl', 'http://192.168.2.21:9300', 'Y', 103, 1, sysdate(), 1, null, '');
INSERT INTO `sys_config` VALUES (1937415863143292928, '000000', '模型默认温度值', 'sys.model.temperature', '0.6', 'Y', 103, 1, sysdate(), 1, null, '');
INSERT INTO `sys_config` VALUES (1937415942835032064, '000000', '模型默认提示词', 'sys.model.prompt', '', 'Y', 103, 1, sysdate(), 1, null, '');

