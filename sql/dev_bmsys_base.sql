
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `table_id` bigint NOT NULL COMMENT '编号',
  `data_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '数据源名称',
  `table_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `package_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (1859866738097065986, 'master', 'order_info_test', '订单信息表(测试)', NULL, NULL, 'OrderInfoTest', 'crud', 'com.revopoint.ai.agent.bmsys.system', 'system', 'infoTest', '订单信息', 'Jian Zhang', '0', '/', '{\"parentMenuId\":\"3\"}', NULL, 1, '2024-11-22 15:49:06', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `column_id` bigint NOT NULL COMMENT '编号',
  `table_id` bigint NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `sort` int NULL DEFAULT NULL COMMENT '排序',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (1859866738097065987, 1859866738097065986, 'id', '测试主键', 'int', 'Long', 'id', '1', '1', '1', NULL, '1', '1', NULL, 'EQ', 'input', '', 1, NULL, 1, NULL, NULL, NULL);
INSERT INTO `gen_table_column` VALUES (1859866738097065988, 1859866738097065986, 'order_title', '订单', 'varchar(255)', 'String', 'orderTitle', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, NULL, 1, NULL, NULL, NULL);
INSERT INTO `gen_table_column` VALUES (1859866738097065989, 1859866738097065986, 'create_time', '创建时间', 'datetime', 'Date', 'createTime', '0', '0', '0', NULL, NULL, NULL, NULL, 'EQ', 'datetime', '', 3, NULL, 1, NULL, NULL, NULL);
INSERT INTO `gen_table_column` VALUES (1859866738097065990, 1859866738097065986, 'remark', '备注', 'varchar(255)', 'String', 'remark', '0', '0', '1', '1', '1', '1', NULL, 'EQ', 'input', '', 4, NULL, 1, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for sys_client
-- ----------------------------
DROP TABLE IF EXISTS `sys_client`;
CREATE TABLE `sys_client`  (
  `id` bigint NOT NULL COMMENT 'id',
  `client_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户端id',
  `client_key` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户端key',
  `client_secret` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户端秘钥',
  `grant_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '授权类型',
  `device_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备类型',
  `active_timeout` int NULL DEFAULT 1800 COMMENT 'token活跃超时时间',
  `timeout` int NULL DEFAULT 604800 COMMENT 'token固定超时',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统授权表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_client
-- ----------------------------
INSERT INTO `sys_client` VALUES (1, 'e5cd7e4891bf95d1d19206ce24a7b32e', 'pc', 'pc123', 'password', 'pc', 18000, 604800, '0', '0', 103, 1, '2024-08-01 11:23:32', 1, '2024-08-01 11:26:52');

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `config_id` bigint NOT NULL COMMENT '参数主键',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '参数配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '000000', '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '000000', '用户管理-账号初始密码', 'sys.user.initPassword', 'Abc666888', 'Y', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-02 11:00:52', '初始化密码 Abc666888');
INSERT INTO `sys_config` VALUES (3, '000000', '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (5, '000000', '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (11, '000000', 'OSS预览列表资源开关', 'sys.oss.previewListResource', 'false', 'Y', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-01 11:27:33', 'true:开启, false:关闭');
INSERT INTO `sys_config` VALUES (12, '000000', '主框架-是否开启水印', 'sys.index.watermark', 'false', 'Y', 103, 1, '2024-08-01 10:33:33', 1, '2024-11-06 16:15:16', 'true:开启，false:关闭');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `dept_id` bigint NOT NULL COMMENT '部门id',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父部门id',
  `ancestors` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '部门名称',
  `dept_category` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '部门类别编码',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `leader` bigint NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '部门表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, '000000', 0, '0', '知象光电', NULL, 0, NULL, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-01 10:46:52');
INSERT INTO `sys_dept` VALUES (101, '000000', 100, '0,100', '深圳公司', NULL, 1, NULL, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-01 10:47:31');
INSERT INTO `sys_dept` VALUES (102, '000000', 100, '0,100', '西安公司', NULL, 2, NULL, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-01 10:47:24');
INSERT INTO `sys_dept` VALUES (103, '000000', 101, '0,100,101', '研发部门', NULL, 1, 1, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-08-01 10:33:33', NULL, NULL);
INSERT INTO `sys_dept` VALUES (104, '000000', 101, '0,100,101', '市场部门', NULL, 2, NULL, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-08-01 10:33:33', NULL, NULL);
INSERT INTO `sys_dept` VALUES (105, '000000', 101, '0,100,101', '测试部门', NULL, 3, NULL, '15888888888', 'xxx@qq.com', '0', '2', 103, 1, '2024-08-01 10:33:33', NULL, NULL);
INSERT INTO `sys_dept` VALUES (106, '000000', 101, '0,100,101', '财务部门', NULL, 4, NULL, '15888888888', 'xxx@qq.com', '0', '2', 103, 1, '2024-08-01 10:33:33', NULL, NULL);
INSERT INTO `sys_dept` VALUES (107, '000000', 101, '0,100,101', '运维部门', NULL, 5, NULL, '15888888888', 'xxx@qq.com', '0', '2', 103, 1, '2024-08-01 10:33:33', NULL, NULL);
INSERT INTO `sys_dept` VALUES (108, '000000', 102, '0,100,102', '市场部门', NULL, 1, NULL, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-08-01 10:33:33', NULL, NULL);
INSERT INTO `sys_dept` VALUES (109, '000000', 102, '0,100,102', '财务部门', NULL, 2, NULL, '15888888888', 'xxx@qq.com', '0', '0', 103, 1, '2024-08-01 10:33:33', NULL, NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `dict_code` bigint NOT NULL COMMENT '字典编码',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `dict_sort` int NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, '000000', 1, '男', '0', 'sys_user_sex', '', '', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, '000000', 2, '女', '1', 'sys_user_sex', '', '', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, '000000', 3, '未知', '2', 'sys_user_sex', '', '', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, '000000', 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, '000000', 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, '000000', 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, '000000', 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (12, '000000', 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, '000000', 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, '000000', 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, '000000', 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, '000000', 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, '000000', 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, '000000', 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (19, '000000', 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (20, '000000', 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (21, '000000', 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (22, '000000', 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (23, '000000', 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (24, '000000', 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (25, '000000', 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (26, '000000', 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (27, '000000', 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (28, '000000', 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (29, '000000', 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (30, '000000', 0, '密码认证', 'password', 'sys_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '密码认证');
INSERT INTO `sys_dict_data` VALUES (31, '000000', 0, '短信认证', 'sms', 'sys_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '短信认证');
INSERT INTO `sys_dict_data` VALUES (32, '000000', 0, '邮件认证', 'email', 'sys_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '邮件认证');
INSERT INTO `sys_dict_data` VALUES (33, '000000', 0, '小程序认证', 'xcx', 'sys_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '小程序认证');
INSERT INTO `sys_dict_data` VALUES (34, '000000', 0, '三方登录认证', 'social', 'sys_grant_type', 'el-check-tag', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '三方登录认证');
INSERT INTO `sys_dict_data` VALUES (35, '000000', 0, 'PC', 'pc', 'sys_device_type', '', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, 'PC');
INSERT INTO `sys_dict_data` VALUES (36, '000000', 0, '安卓', 'android', 'sys_device_type', '', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '安卓');
INSERT INTO `sys_dict_data` VALUES (37, '000000', 0, 'iOS', 'ios', 'sys_device_type', '', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, 'iOS');
INSERT INTO `sys_dict_data` VALUES (38, '000000', 0, '小程序', 'xcx', 'sys_device_type', '', 'default', 'N', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '小程序');
INSERT INTO `sys_dict_data` VALUES (1819264567395876866, '000000', 0, '中国', 'CN', 'zone_type', '', 'default', 'N', 103, 1, '2024-08-02 14:50:48', 1, '2024-08-02 14:50:48', '');
INSERT INTO `sys_dict_data` VALUES (1819264649025421313, '000000', 0, '欧盟', 'EU', 'zone_type', '', 'default', 'N', 103, 1, '2024-08-02 14:51:07', 1, '2024-08-02 14:51:07', '');
INSERT INTO `sys_dict_data` VALUES (1819264683976556546, '000000', 0, '美国', 'US', 'zone_type', '', 'default', 'N', 103, 1, '2024-08-02 14:51:16', 1, '2024-08-02 14:51:20', '');
INSERT INTO `sys_dict_data` VALUES (1819265101334970369, '000000', 0, '正常', 'N', 'user_status', '', 'primary', 'N', 103, 1, '2024-08-02 14:52:55', 1, '2024-08-02 14:52:55', '');
INSERT INTO `sys_dict_data` VALUES (1819265167399452674, '000000', 0, '禁用', 'D', 'user_status', '', 'danger', 'N', 103, 1, '2024-08-02 14:53:11', 1, '2024-08-02 14:53:11', '');
INSERT INTO `sys_dict_data` VALUES (1819306843530764289, '000000', 0, '登录', 'SI', 'userlog_active_type', '', 'default', 'N', 103, 1, '2024-08-02 17:38:47', 1, '2024-08-02 17:38:47', '');
INSERT INTO `sys_dict_data` VALUES (1819307071570878466, '000000', 0, '登出', 'SO', 'userlog_active_type', '', 'default', 'N', 103, 1, '2024-08-02 17:39:42', 1, '2024-08-02 17:39:42', '');
INSERT INTO `sys_dict_data` VALUES (1819307115984363522, '000000', 0, '注册', 'RE', 'userlog_active_type', '', 'default', 'N', 103, 1, '2024-08-02 17:39:52', 1, '2024-08-02 17:39:52', '');
INSERT INTO `sys_dict_data` VALUES (1819307153305280514, '000000', 0, '修改密码', 'CP', 'userlog_active_type', '', 'default', 'N', 103, 1, '2024-08-02 17:40:01', 1, '2024-08-02 17:40:01', '');
INSERT INTO `sys_dict_data` VALUES (1819307188839424001, '000000', 0, '重置密码', 'RP', 'userlog_active_type', '', 'default', 'N', 103, 1, '2024-08-02 17:40:10', 1, '2024-08-02 17:40:14', '');
INSERT INTO `sys_dict_data` VALUES (1819307259677024257, '000000', 0, '激活设备', 'AC', 'userlog_active_type', '', 'default', 'N', 103, 1, '2024-08-02 17:40:26', 1, '2024-08-02 17:40:26', '');
INSERT INTO `sys_dict_data` VALUES (1820754042441646082, '000000', 100, '注销', 'UR', 'userlog_active_type', '', 'default', 'N', 103, 1, '2024-08-06 17:29:26', 1, '2024-08-06 17:29:31', '');

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint NOT NULL COMMENT '字典主键',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `tenant_id`(`tenant_id` ASC, `dict_type` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '000000', '用户性别', 'sys_user_sex', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '000000', '菜单状态', 'sys_show_hide', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '000000', '系统开关', 'sys_normal_disable', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (6, '000000', '系统是否', 'sys_yes_no', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '000000', '通知类型', 'sys_notice_type', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '000000', '通知状态', 'sys_notice_status', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '000000', '操作类型', 'sys_oper_type', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '000000', '系统状态', 'sys_common_status', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (11, '000000', '授权类型', 'sys_grant_type', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '认证授权类型');
INSERT INTO `sys_dict_type` VALUES (12, '000000', '设备类型', 'sys_device_type', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '客户端设备类型');

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `info_id` bigint NOT NULL COMMENT '访问ID',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户账号',
  `client_key` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '客户端',
  `device_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备类型',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '提示消息',
  `login_time` datetime NULL DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE,
  INDEX `idx_sys_logininfor_s`(`status` ASC) USING BTREE,
  INDEX `idx_sys_logininfor_lt`(`login_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (1854062551051018242, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '1', '密码输入错误1次', '2024-11-06 15:25:34');
INSERT INTO `sys_logininfor` VALUES (1854062628339458050, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 15:25:52');
INSERT INTO `sys_logininfor` VALUES (1854066387593469954, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 15:40:48');
INSERT INTO `sys_logininfor` VALUES (1854066518619332610, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 15:41:20');
INSERT INTO `sys_logininfor` VALUES (1854066520032813057, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 15:41:20');
INSERT INTO `sys_logininfor` VALUES (1854066799746752513, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 15:42:27');
INSERT INTO `sys_logininfor` VALUES (1854067161052487681, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 15:43:53');
INSERT INTO `sys_logininfor` VALUES (1854067190488113154, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 15:44:00');
INSERT INTO `sys_logininfor` VALUES (1854067869801783297, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 15:46:42');
INSERT INTO `sys_logininfor` VALUES (1854067902748041218, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 15:46:50');
INSERT INTO `sys_logininfor` VALUES (1854068400985219074, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 15:48:48');
INSERT INTO `sys_logininfor` VALUES (1854068430710251521, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 15:48:55');
INSERT INTO `sys_logininfor` VALUES (1854069610567966722, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 15:53:37');
INSERT INTO `sys_logininfor` VALUES (1854069654687850497, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 15:53:47');
INSERT INTO `sys_logininfor` VALUES (1854072219886428161, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:03:59');
INSERT INTO `sys_logininfor` VALUES (1854072263079370754, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:04:09');
INSERT INTO `sys_logininfor` VALUES (1854072555594326017, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:05:19');
INSERT INTO `sys_logininfor` VALUES (1854072586296631297, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:05:26');
INSERT INTO `sys_logininfor` VALUES (1854072678722314242, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:05:48');
INSERT INTO `sys_logininfor` VALUES (1854072850219016193, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:06:29');
INSERT INTO `sys_logininfor` VALUES (1854072868581679106, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:06:34');
INSERT INTO `sys_logininfor` VALUES (1854072882292858882, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:06:37');
INSERT INTO `sys_logininfor` VALUES (1854072998177284098, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:07:04');
INSERT INTO `sys_logininfor` VALUES (1854073007085985794, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:07:07');
INSERT INTO `sys_logininfor` VALUES (1854073357285203969, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:08:30');
INSERT INTO `sys_logininfor` VALUES (1854073369666789377, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:08:33');
INSERT INTO `sys_logininfor` VALUES (1854073433889972225, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:08:48');
INSERT INTO `sys_logininfor` VALUES (1854073450491027457, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:08:52');
INSERT INTO `sys_logininfor` VALUES (1854073513187483650, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:09:07');
INSERT INTO `sys_logininfor` VALUES (1854073526781222914, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:09:10');
INSERT INTO `sys_logininfor` VALUES (1854073928738152450, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:10:46');
INSERT INTO `sys_logininfor` VALUES (1854074105213493250, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:11:28');
INSERT INTO `sys_logininfor` VALUES (1854074218363232258, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:11:55');
INSERT INTO `sys_logininfor` VALUES (1854074230363136002, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:11:58');
INSERT INTO `sys_logininfor` VALUES (1854074285862166529, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:12:11');
INSERT INTO `sys_logininfor` VALUES (1854074300676448257, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:12:15');
INSERT INTO `sys_logininfor` VALUES (1854075070431895554, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '退出成功', '2024-11-06 16:15:19');
INSERT INTO `sys_logininfor` VALUES (1854075082104643586, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-06 16:15:21');
INSERT INTO `sys_logininfor` VALUES (1859865165568610305, '000000', 'admin', 'pc', 'pc', '0:0:0:0:0:0:0:1', 'TODO', 'Chrome', 'Windows 10 or Windows Server 2016', '0', '登录成功', '2024-11-22 15:43:05');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint NOT NULL COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组件路径',
  `query_param` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '路由参数',
  `is_frame` int NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` int NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '显示状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 10, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-05 14:07:27', '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 30, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-05 14:07:37', '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 40, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-05 14:07:44', '系统工具目录');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'sys-user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-02 17:34:05', '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '后台参数', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-02 11:02:23', '参数设置菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (115, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 103, 1, '2024-08-01 10:33:33', 1, '2024-11-06 16:41:13', '代码生成菜单');
INSERT INTO `sys_menu` VALUES (123, '客户端管理', 1, 11, 'client', 'system/client/index', '', 1, 0, 'C', '1', '0', 'system:client:list', 'international', 103, 1, '2024-08-01 10:33:33', 1, '2024-08-01 11:27:22', '客户端管理菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1001, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '日志导出', 500, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 115, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 115, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 115, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 115, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 115, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 115, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1061, '客户端管理查询', 123, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:query', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1062, '客户端管理新增', 123, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:add', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1063, '客户端管理修改', 123, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:edit', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1064, '客户端管理删除', 123, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:remove', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_menu` VALUES (1065, '客户端管理导出', 123, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:client:export', '#', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `notice_id` bigint NOT NULL COMMENT '公告ID',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `notice_title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '公告标题',
  `notice_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` longblob NULL COMMENT '公告内容',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '通知公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1819203819118399490, '000000', '测试公告', '2', 0x3C703EE4BB8EE8BF99E4B8AAE8A792E5BAA6E69DA5E79C8B2C203C2F703E3C703EE99A8FE69CBAE4B880E6AEB5E5BA9FE8AF9D2C20E588B0E5BA95E5BA94E8AFA5E5A682E4BD95E5AE9E3C7370616E207374796C653D22636F6C6F723A20726762283233302C20302C2030293B223EE78EB02E20E8BF99E698AFE4B88DE58FAFE981BFE5858DE79A842E203C2F7370616E3EE8BF99E6A0B7E79C8BE69DA52C20E68980E8B093E99A8FE69CBAE4B880E6AEB5E5BA9FE8AF9D2C20E585B3E994AEE698AFE99A8FE69CBAE4B880E6AEB5E5BA9FE8AF9DE99C80E8A681E5A682E4BD95E586992E203C2F703E3C703EE99A8FE69CBAE4B880E6AEB53C753EE5BA9FE8AF9DE79A84E58F91E7949F2C20E588B03C2F753EE5BA95E99C80E8A681E5A682E4BD95E5819AE588B02C20E4B88DE99A8FE69CBAE4B880E6AEB5E5BA9FE8AF9DE79A84E58F91E7949F2C20E58F88E4BC9AE5A682E4BD95E4BAA7E7949F2E20E5AFB9E68891E4B8AAE4BABAE8808CE8A880EFBC8C78E4B88DE4BB85E4BB85E698AFE4B880E4B8AAE9878DE5A4A7E79A84E4BA8BE4BBB6EFBC8CE8BF98E58FAFE883BD3C7374726F6E673EE4BC9AE694B9E58F98E68891E79A84E4BABA3C2F7374726F6E673EE7949F2E20E997AEE9A298E79A84E585B3E994AEE7A9B6E7AB9FE4B8BAE4BD953F20E5B1A0E6A0BCE6B685E5A4ABE8AFB4E8BF87E4B880E58FA5E89197E5908DE79A84E8AF9D2C20E4BDA0E683B3E68890E4B8BAE5B9B8E7A68FE79A84E4BABAE59097EFBC9FE4BD86E684BFE4BDA0E9A696E58588E5ADA6E4BC9AE59083E5BE97E8B5B7E88BA6E38082E68891E5B88CE69C9BE8AFB8E4BD8DE4B99FE883BDE5A5BD3C2F703E, '0', 103, 1, '2024-08-02 10:49:24', 1, '2024-08-02 10:49:24', '');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint NOT NULL COMMENT '日志主键',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '模块标题',
  `business_type` int NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求方式',
  `operator_type` int NULL DEFAULT 0 COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '返回参数',
  `status` int NULL DEFAULT 0 COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint NULL DEFAULT 0 COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE,
  INDEX `idx_sys_oper_log_bt`(`business_type` ASC) USING BTREE,
  INDEX `idx_sys_oper_log_s`(`status` ASC) USING BTREE,
  INDEX `idx_sys_oper_log_ot`(`oper_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (1854063039351889922, '000000', '菜单管理', 3, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/bmsys-api/system/menu/1819303810503770113', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":601,\"msg\":\"存在子菜单,不允许删除\"}', 0, '', '2024-11-06 15:27:30', 10);
INSERT INTO `sys_oper_log` VALUES (1854063058901540866, '000000', '菜单管理', 3, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/bmsys-api/system/menu/1819266608637898753', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":601,\"msg\":\"存在子菜单,不允许删除\"}', 0, '', '2024-11-06 15:27:35', 6);
INSERT INTO `sys_oper_log` VALUES (1854074202269687810, '000000', '参数管理', 2, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/bmsys-api/system/config', '0:0:0:0:0:0:0:1', '', '{\"configId\":12,\"configName\":\"主框架-是否开启水印\",\"configKey\":\"sys.index.watermark\",\"configValue\":\"false\",\"configType\":\"Y\",\"remark\":\"true:开启，false:关闭\",\"createTime\":-61391597187000,\"params\":{}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-06 16:11:52', 19);
INSERT INTO `sys_oper_log` VALUES (1854074207730671617, '000000', '参数管理', 9, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysConfigController.refreshCache()', 'DELETE', 1, 'admin', '研发部门', '/bmsys-api/system/config/refreshCache', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-06 16:11:53', 3);
INSERT INTO `sys_oper_log` VALUES (1854074265683369985, '000000', '参数管理', 2, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/bmsys-api/system/config', '0:0:0:0:0:0:0:1', '', '{\"configId\":12,\"configName\":\"主框架-是否开启水印\",\"configKey\":\"sys.index.watermark\",\"configValue\":\"true\",\"configType\":\"Y\",\"remark\":\"true:开启，false:关闭\",\"createTime\":-61391597187000,\"params\":{}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-06 16:12:07', 8);
INSERT INTO `sys_oper_log` VALUES (1854074276420788225, '000000', '参数管理', 9, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysConfigController.refreshCache()', 'DELETE', 1, 'admin', '研发部门', '/bmsys-api/system/config/refreshCache', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-06 16:12:09', 2);
INSERT INTO `sys_oper_log` VALUES (1854075060608835586, '000000', '参数管理', 2, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysConfigController.edit()', 'PUT', 1, 'admin', '研发部门', '/bmsys-api/system/config', '0:0:0:0:0:0:0:1', '', '{\"configId\":12,\"configName\":\"主框架-是否开启水印\",\"configKey\":\"sys.index.watermark\",\"configValue\":\"false\",\"configType\":\"Y\",\"remark\":\"true:开启，false:关闭\",\"createTime\":1722479613000,\"params\":{}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-06 16:15:16', 8);
INSERT INTO `sys_oper_log` VALUES (1854081590330662914, '000000', '菜单管理', 2, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/bmsys-api/system/menu', '0:0:0:0:0:0:0:1', '', '{\"menuId\":115,\"parentId\":3,\"menuName\":\"代码生成\",\"orderNum\":2,\"path\":\"gen\",\"component\":\"tool/gen/index\",\"queryParam\":\"\",\"isFrame\":\"1\",\"isCache\":\"0\",\"menuType\":\"C\",\"visible\":\"0\",\"status\":\"0\",\"perms\":\"tool:gen:list\",\"icon\":\"code\",\"remark\":\"代码生成菜单\",\"createDept\":103,\"createTime\":1722479613000,\"params\":{}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-06 16:41:13', 18);
INSERT INTO `sys_oper_log` VALUES (1859865375233478658, '000000', '代码生成', 3, 'generator.controller.system.com.revopoint.ai.agent.bmsys.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/bmsys-api/tool/gen/1859865297487859713', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 15:43:55', 13);
INSERT INTO `sys_oper_log` VALUES (1859866982457217025, '000000', '代码生成', 2, 'generator.controller.system.com.revopoint.ai.agent.bmsys.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/bmsys-api/tool/gen', '0:0:0:0:0:0:0:1', '', '{\"tableId\":1859866738097065986,\"dataName\":\"master\",\"tableName\":\"order_info_test\",\"tableComment\":\"订单信息表(测试)\",\"className\":\"OrderInfoTest\",\"tplCategory\":\"crud\",\"packageName\":\"com.revopoint.ai.agent.bmsys.modulename\",\"moduleName\":\"system\",\"businessName\":\"infoTest\",\"functionName\":\"订单信息\",\"functionAuthor\":\"Jian Zhang\",\"genType\":\"0\",\"genPath\":\"/\",\"columns\":[{\"columnId\":1859866738097065987,\"tableId\":1859866738097065986,\"columnName\":\"id\",\"columnComment\":\"测试主键\",\"columnType\":\"int\",\"javaType\":\"Long\",\"javaField\":\"id\",\"isPk\":\"1\",\"isIncrement\":\"1\",\"isRequired\":\"1\",\"isEdit\":\"1\",\"isList\":\"1\",\"queryType\":\"EQ\",\"htmlType\":\"input\",\"dictType\":\"\",\"sort\":1,\"createBy\":1,\"params\":{}},{\"columnId\":1859866738097065988,\"tableId\":1859866738097065986,\"columnName\":\"order_title\",\"columnComment\":\"订单\",\"columnType\":\"varchar(255)\",\"javaType\":\"String\",\"javaField\":\"orderTitle\",\"isPk\":\"0\",\"isIncrement\":\"0\",\"isRequired\":\"1\",\"isInsert\":\"1\",\"isEdit\":\"1\",\"isList\":\"1\",\"isQuery\":\"1\",\"queryType\":\"EQ\",\"htmlType\":\"input\",\"dictType\":\"\",\"sort\":2,\"createBy\":1,\"params\":{}},{\"columnId\":1859866738097065989,\"tableId\":1859866738097065986,\"columnName\":\"create_time\",\"columnComment\":\"创建时间\",\"columnType\":\"datetime\",\"javaType\":\"Date\",\"javaField\":\"createTime\",\"isPk\":\"0\",\"isIncrement\":\"0\",\"isRequired\":\"0\",\"queryType\":\"EQ\",\"htmlType\":\"datetime\",\"dictType\":\"\",\"sort\":3,\"createBy\":1,\"params\":{}},{\"columnId\":1859866738097065990,\"tableId\":1859866738097065986,\"columnName\":\"remark\",\"columnComment\":\"备注\",\"columnType\":\"varchar(255)\",\"javaType\":\"String\",\"javaField\":\"remark\",\"isPk\":\"0\",\"isIncrement\":\"0\",\"isRequired\":\"1\",\"isInsert\":\"1\",\"isEdit\":\"1\",\"isList\":\"1\",\"queryType\":\"EQ\",\"htmlType\":\"input\",\"dictType\":\"\",\"sort\":4,\"createBy\":1,\"params\":{}}],\"options\":\"{\\\"parentMenuId\\\":\\\"3\\\"}\",\"parentMenuId\":\"3\",\"params\":{\"parentMenuId\":\"3\"}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 15:50:18', 23);
INSERT INTO `sys_oper_log` VALUES (1859867117811601409, '000000', '菜单管理', 3, 'system.controller.system.com.revopoint.ai.agent.bmsys.SysMenuController.remove()', 'DELETE', 1, 'admin', '研发部门', '/bmsys-api/system/menu/1820384991857049602', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":601,\"msg\":\"菜单已分配,不允许删除\"}', 0, '', '2024-11-22 15:50:50', 9);
INSERT INTO `sys_oper_log` VALUES (1859869076538986498, '000000', '代码生成', 8, 'generator.controller.system.com.revopoint.ai.agent.bmsys.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/bmsys-api/tool/gen/batchGenCode', '0:0:0:0:0:0:0:1', '', '{\"tableIdStr\":\"1859866738097065986\"}', '', 0, '', '2024-11-22 15:58:37', 47);
INSERT INTO `sys_oper_log` VALUES (1859869793232293889, '000000', '代码生成', 8, 'generator.controller.system.com.revopoint.ai.agent.bmsys.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/bmsys-api/tool/gen/batchGenCode', '0:0:0:0:0:0:0:1', '', '{\"tableIdStr\":\"1859866738097065986\"}', '', 0, '', '2024-11-22 16:01:28', 47);
INSERT INTO `sys_oper_log` VALUES (1859871029524369410, '000000', '代码生成', 2, 'generator.controller.system.com.revopoint.ai.agent.bmsys.GenController.editSave()', 'PUT', 1, 'admin', '研发部门', '/bmsys-api/tool/gen', '0:0:0:0:0:0:0:1', '', '{\"tableId\":1859866738097065986,\"dataName\":\"master\",\"tableName\":\"order_info_test\",\"tableComment\":\"订单信息表(测试)\",\"className\":\"OrderInfoTest\",\"tplCategory\":\"crud\",\"packageName\":\"com.revopoint.ai.agent.bmsys.system\",\"moduleName\":\"system\",\"businessName\":\"infoTest\",\"functionName\":\"订单信息\",\"functionAuthor\":\"Jian Zhang\",\"genType\":\"0\",\"genPath\":\"/\",\"columns\":[{\"columnId\":1859866738097065987,\"tableId\":1859866738097065986,\"columnName\":\"id\",\"columnComment\":\"测试主键\",\"columnType\":\"int\",\"javaType\":\"Long\",\"javaField\":\"id\",\"isPk\":\"1\",\"isIncrement\":\"1\",\"isRequired\":\"1\",\"isEdit\":\"1\",\"isList\":\"1\",\"queryType\":\"EQ\",\"htmlType\":\"input\",\"dictType\":\"\",\"sort\":1,\"createBy\":1,\"params\":{}},{\"columnId\":1859866738097065988,\"tableId\":1859866738097065986,\"columnName\":\"order_title\",\"columnComment\":\"订单\",\"columnType\":\"varchar(255)\",\"javaType\":\"String\",\"javaField\":\"orderTitle\",\"isPk\":\"0\",\"isIncrement\":\"0\",\"isRequired\":\"1\",\"isInsert\":\"1\",\"isEdit\":\"1\",\"isList\":\"1\",\"isQuery\":\"1\",\"queryType\":\"EQ\",\"htmlType\":\"input\",\"dictType\":\"\",\"sort\":2,\"createBy\":1,\"params\":{}},{\"columnId\":1859866738097065989,\"tableId\":1859866738097065986,\"columnName\":\"create_time\",\"columnComment\":\"创建时间\",\"columnType\":\"datetime\",\"javaType\":\"Date\",\"javaField\":\"createTime\",\"isPk\":\"0\",\"isIncrement\":\"0\",\"isRequired\":\"0\",\"queryType\":\"EQ\",\"htmlType\":\"datetime\",\"dictType\":\"\",\"sort\":3,\"createBy\":1,\"params\":{}},{\"columnId\":1859866738097065990,\"tableId\":1859866738097065986,\"columnName\":\"remark\",\"columnComment\":\"备注\",\"columnType\":\"varchar(255)\",\"javaType\":\"String\",\"javaField\":\"remark\",\"isPk\":\"0\",\"isIncrement\":\"0\",\"isRequired\":\"1\",\"isInsert\":\"1\",\"isEdit\":\"1\",\"isList\":\"1\",\"queryType\":\"EQ\",\"htmlType\":\"input\",\"dictType\":\"\",\"sort\":4,\"createBy\":1,\"params\":{}}],\"options\":\"{\\\"parentMenuId\\\":\\\"3\\\"}\",\"parentMenuId\":\"3\",\"params\":{\"parentMenuId\":\"3\"}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 16:06:23', 17);
INSERT INTO `sys_oper_log` VALUES (1859871041180340226, '000000', '代码生成', 8, 'generator.controller.system.com.revopoint.ai.agent.bmsys.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/bmsys-api/tool/gen/batchGenCode', '0:0:0:0:0:0:0:1', '', '{\"tableIdStr\":\"1859866738097065986\"}', '', 0, '', '2024-11-22 16:06:26', 45);
INSERT INTO `sys_oper_log` VALUES (1859872409475588098, '000000', '代码生成', 2, 'generator.controller.system.com.revopoint.ai.agent.bmsys.GenController.synchDb()', 'GET', 1, 'admin', '研发部门', '/bmsys-api/tool/gen/synchDb/1859866738097065986', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 16:11:52', 56);
INSERT INTO `sys_oper_log` VALUES (1859872463288508418, '000000', '代码生成', 8, 'generator.controller.system.com.revopoint.ai.agent.bmsys.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/bmsys-api/tool/gen/batchGenCode', '0:0:0:0:0:0:0:1', '', '{\"tableIdStr\":\"1859866738097065986\"}', '', 0, '', '2024-11-22 16:12:05', 139);
INSERT INTO `sys_oper_log` VALUES (1859872671854448641, '000000', '订单信息', 1, 'com.revopoint.ai.agent.bmsys.system.controller.OrderInfoTestController.add()', 'POST', 1, 'admin', '研发部门', '/bmsys-api/system/infoTest', '0:0:0:0:0:0:0:1', '', '{\"orderTitle\":\"4546345\",\"remark\":\"56745\",\"params\":{}}', '', 1, '\r\n### Error updating database.  Cause: com.mysql.cj.jdbc.exceptions.MysqlDataTruncation: Data truncation: Out of range value for column \'id\' at row 1\r\n### The error may exist in com/revopoint/base/bmsys/system/mapper/OrderInfoTestMapper.java (best guess)\r\n### The error may involve com.revopoint.ai.agent.bmsys.system.mapper.OrderInfoTestMapper.insert-Inline\r\n### The error occurred while setting parameters\r\n### SQL: INSERT INTO order_info_test  ( id, order_title, remark )  VALUES (  ?, ?, ?  )\r\n### Cause: com.mysql.cj.jdbc.exceptions.MysqlDataTruncation: Data truncation: Out of range value for column \'id\' at row 1\n; Data truncation: Out of range value for column \'id\' at row 1', '2024-11-22 16:12:54', 99);
INSERT INTO `sys_oper_log` VALUES (1859872772794568706, '000000', '订单信息', 1, 'com.revopoint.ai.agent.bmsys.system.controller.OrderInfoTestController.add()', 'POST', 1, 'admin', '研发部门', '/bmsys-api/system/infoTest', '0:0:0:0:0:0:0:1', '', '{\"id\":1859872772794568705,\"orderTitle\":\"4546345\",\"remark\":\"56745\",\"params\":{}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 16:13:18', 6);
INSERT INTO `sys_oper_log` VALUES (1859872796429471745, '000000', '订单信息', 2, 'com.revopoint.ai.agent.bmsys.system.controller.OrderInfoTestController.edit()', 'PUT', 1, 'admin', '研发部门', '/bmsys-api/system/infoTest', '0:0:0:0:0:0:0:1', '', '{\"id\":1859872772794568705,\"orderTitle\":\"454634511\",\"remark\":\"56745\",\"params\":{}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 16:13:24', 8);
INSERT INTO `sys_oper_log` VALUES (1859872842545844225, '000000', '订单信息', 3, 'com.revopoint.ai.agent.bmsys.system.controller.OrderInfoTestController.remove()', 'DELETE', 1, 'admin', '研发部门', '/bmsys-api/system/infoTest/1859872772794568705', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 16:13:35', 10);
INSERT INTO `sys_oper_log` VALUES (1859872854067597314, '000000', '订单信息', 1, 'com.revopoint.ai.agent.bmsys.system.controller.OrderInfoTestController.add()', 'POST', 1, 'admin', '研发部门', '/bmsys-api/system/infoTest', '0:0:0:0:0:0:0:1', '', '{\"id\":1859872854021459970,\"orderTitle\":\"wetr3\",\"remark\":\"trhg\",\"params\":{}}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 16:13:38', 6);
INSERT INTO `sys_oper_log` VALUES (1859872861600567297, '000000', '订单信息', 5, 'com.revopoint.ai.agent.bmsys.system.controller.OrderInfoTestController.export()', 'POST', 1, 'admin', '研发部门', '/bmsys-api/system/infoTest/export', '0:0:0:0:0:0:0:1', '', '{\"params\":{}}', '', 0, '', '2024-11-22 16:13:40', 779);
INSERT INTO `sys_oper_log` VALUES (1859872892005076993, '000000', '订单信息', 3, 'com.revopoint.ai.agent.bmsys.system.controller.OrderInfoTestController.remove()', 'DELETE', 1, 'admin', '研发部门', '/bmsys-api/system/infoTest/1859872854021459970', '0:0:0:0:0:0:0:1', '', '{}', '{\"code\":200,\"msg\":\"操作成功\"}', 0, '', '2024-11-22 16:13:47', 6);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `post_id` bigint NOT NULL COMMENT '岗位ID',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `dept_id` bigint NOT NULL COMMENT '部门id',
  `post_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '岗位编码',
  `post_category` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '岗位类别编码',
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '岗位名称',
  `post_sort` int NOT NULL COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态（0正常 1停用）',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '岗位信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, '000000', 103, 'ceo', NULL, '董事长', 1, '0', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_post` VALUES (2, '000000', 100, 'se', NULL, '项目经理', 2, '0', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_post` VALUES (3, '000000', 100, 'hr', NULL, '人力资源', 3, '0', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_post` VALUES (1818841242307895297, '000000', 103, 'dev', '', '开发人员', 9, '0', 103, 1, '2024-08-01 10:48:39', 1, '2024-08-01 10:49:02', '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '部门树选择项是否关联显示',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '000000', '超级管理员', 'superadmin', 1, '1', 1, 1, '0', '0', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (3, '000000', '本部门及以下', 'test1', 3, '4', 1, 1, '0', '2', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_role` VALUES (4, '000000', '仅本人', 'test2', 4, '5', 1, 1, '0', '2', 103, 1, '2024-08-01 10:33:33', NULL, NULL, '');
INSERT INTO `sys_role` VALUES (1818841707930165250, '000000', '管理员', 'commonadmin', 1, '1', 1, 1, '0', '2', 103, 1, '2024-08-01 10:50:30', 1, '2024-08-01 10:50:30', '');
INSERT INTO `sys_role` VALUES (1819196570601988097, '000000', 'test', 'test', 1, '1', 1, 1, '0', '2', 103, 1, '2024-08-02 10:20:36', 1, '2024-08-02 10:20:36', '');
INSERT INTO `sys_role` VALUES (1819203906015989762, '000000', '管理员', 'cadmin', 1, '1', 1, 1, '0', '0', 103, 1, '2024-08-02 10:49:45', 1, '2024-08-14 10:54:40', '');

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `dept_id` bigint NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和部门关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `menu_id` bigint NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 100);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 101);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 102);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 103);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 104);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 108);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 500);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 501);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1001);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1002);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1003);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1004);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1005);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1006);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1007);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1008);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1009);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1010);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1011);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1012);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1013);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1017);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1018);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1019);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1021);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1022);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1023);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1040);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1042);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1043);
INSERT INTO `sys_role_menu` VALUES (1819203906015989762, 1045);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `tenant_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '000000' COMMENT '租户编号',
  `dept_id` bigint NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'sys_user' COMMENT '用户类型（sys_user系统用户）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像地址',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '密码',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '帐号状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `create_dept` bigint NULL DEFAULT NULL COMMENT '创建部门',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` bigint NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, '000000', 103, 'admin', '超管', 'sys_user', 'abc@test.com', '18888888888', '0', NULL, '$2a$10$2XsvntL4OeJEgtjjhveFA.cB84m25681dBHibV/RAOSeWDIr/NxM.', '0', '0', '0:0:0:0:0:0:0:1', '2024-11-22 15:43:05', 103, 1, '2024-08-01 10:33:33', 1, '2024-11-22 15:43:05', '管理员');
INSERT INTO `sys_user` VALUES (1823552428527284225, '000000', 100, 'revopoint', '知象光电', 'sys_user', '', '', '2', NULL, '$2a$10$urHKp6btuYzP.103iS//hejS04F4dohXuCYA2NYX3E7pT3niGbc1i', '0', '0', '113.87.80.217', '2024-08-14 10:54:48', 103, 1, '2024-08-14 10:49:14', 1823552428527284225, '2024-08-14 10:54:48', '');

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `post_id` bigint NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户和角色关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (1823552428527284225, 1819203906015989762);

SET FOREIGN_KEY_CHECKS = 1;
