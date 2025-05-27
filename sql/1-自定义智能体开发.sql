-- 修改原先dify智能体的菜单

UPDATE `sys_menu` SET `menu_name` = 'Dify智能体授权', `parent_id` = 1905543863208636417, `order_num` = 1, `path` = 'agent-grant-dify', `component` = 'agent/dify-manage/index',  `perms` = 'agent:difymanage:grant' WHERE `menu_id` = 1905544444765663234;
UPDATE `sys_menu` SET `menu_name` = 'Dify智能体查询', `perms` = 'agent:difymanage:list', `icon` = '', `create_dept` = NULL, `create_by` = NULL, `create_time` = '2025-03-31 17:02:32', `update_by` = 1, `update_time` = '2025-04-07 16:19:46', `remark` = '' WHERE `menu_id` = 1906633193939288065;
UPDATE `sys_menu` SET `menu_name` = 'Dify智能体新增', `perms` = 'agent:difymanage:add', `icon` = '', `create_dept` = NULL, `create_by` = NULL, `create_time` = '2025-03-31 17:02:51', `update_by` = NULL, `update_time` = '2025-03-31 17:02:51', `remark` = '' WHERE `menu_id` = 1906633275480752130;
UPDATE `sys_menu` SET `menu_name` = 'Dify智能体修改', `perms` = 'agent:difymanage:edit', `icon` = '', `create_dept` = NULL, `create_by` = NULL, `create_time` = '2025-03-31 17:03:11', `update_by` = NULL, `update_time` = '2025-03-31 17:03:11', `remark` = '' WHERE `menu_id` = 1906633358762852353;
UPDATE `sys_menu` SET `menu_name` = 'Dify智能体删除', `perms` = 'agent:difymanage:remove', `icon` = '', `create_dept` = NULL, `create_by` = NULL, `create_time` = '2025-03-31 17:03:31', `update_by` = NULL, `update_time` = '2025-03-31 17:03:31', `remark` = '' WHERE `menu_id` = 1906633445006131201;
UPDATE `sys_menu` SET `menu_name` = 'Dify智能体同步', `perms` = 'agent:difymanage:sync', `icon` = '', `create_dept` = NULL, `create_by` = NULL, `create_time` = '2025-03-31 17:04:52', `update_by` = NULL, `update_time` = '2025-03-31 17:04:52', `remark` = '' WHERE `menu_id` = 1906633781410283522;
UPDATE `sys_menu` SET `menu_name` = 'Dify智能体详情', `perms` = 'agent:difymanage:query' WHERE `menu_id` = 1909160803487981569;


-- 通用智能体菜单配置
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query_param`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_dept`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (1919961827747844097, '通用智能体APP授权', 1905543863208636417, 1, 'agentapp', 'agent/agentapp/index', NULL, 1, 0, 'C', '0', '0', 'system:agentapp:list', 'dict', 103, 1, '2025-05-07 13:13:58', 1, '2025-05-07 13:20:47', '通用智能体APP菜单');
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query_param`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_dept`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (1919961827747844098, '通用智能体APP查询', 1919961827747844097, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:agentapp:query', '#', 103, 1, '2025-05-07 13:13:58', NULL, NULL, '');
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query_param`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_dept`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (1919961827747844099, '通用智能体APP新增', 1919961827747844097, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:agentapp:add', '#', 103, 1, '2025-05-07 13:13:58', NULL, NULL, '');
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query_param`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_dept`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (1919961827747844100, '通用智能体APP修改', 1919961827747844097, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:agentapp:edit', '#', 103, 1, '2025-05-07 13:13:58', NULL, NULL, '');
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query_param`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_dept`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (1919961827747844101, '通用智能体APP删除', 1919961827747844097, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:agentapp:remove', '#', 103, 1, '2025-05-07 13:13:58', NULL, NULL, '');
INSERT INTO `sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query_param`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_dept`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (1919961827747844102, '通用智能体APP导出', 1919961827747844097, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:agentapp:export', '#', 103, 1, '2025-05-07 13:13:58', NULL, NULL, '');

-- 新建通用智能体的数据表

CREATE TABLE `agent_app`  (
                                                   `id` bigint NOT NULL COMMENT '主键ID',
                                                   `app_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'APP的ID',
                                                   `app_secret` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'APP的秘钥',
                                                   `app_jwt_pub_key` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'Jwt的公钥',
                                                   `app_jwt_priv_key` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'Jwt的私钥',
                                                   `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '智能体名称',
                                                   `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '智能体描述',
                                                   `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '智能体链接',
                                                   `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT 'link' COMMENT '智能体类型：link-链接类型',
                                                   `logo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '智能体logo',
                                                   `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
                                                   `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT 'N' COMMENT '智能体状态，N-正常，D-禁用',
                                                   `token_param_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'client_token' COMMENT 'token传递的参数名，默认client_token',
                                                   `create_time` datetime NULL DEFAULT NULL COMMENT '创建日期',
                                                   `create_by` bigint NULL DEFAULT NULL COMMENT '创建人',
                                                   `update_time` datetime NULL DEFAULT NULL COMMENT '更新日期',
                                                   PRIMARY KEY (`id`) USING BTREE,
                                                   UNIQUE INDEX `unq_app_id`(`app_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '通用智能体APP' ROW_FORMAT = Dynamic;


CREATE TABLE `app_privilege`  (
                                                       `id` bigint NOT NULL COMMENT '主键ID',
                                                       `entity_id` bigint NOT NULL COMMENT '实体ID，部门ID或个人ID',
                                                       `entity_type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '实体类型，D-部门，P-个人',
                                                       `app_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '智能体的id',
                                                       `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类型：dify-dify，agent-通用agent',
                                                       PRIMARY KEY (`id`, `entity_id`) USING BTREE,
                                                       INDEX `idx_app_code`(`app_code` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '智能体权限表' ROW_FORMAT = Dynamic;

