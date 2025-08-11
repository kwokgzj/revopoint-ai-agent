# 通用授权组件

本目录包含了用于统一管理应用授权功能的通用Vue组件，支持部门权限和个人权限的批量和单个授权操作。

## 📁 目录结构

```
Authorization/
├── README.md                # 使用说明文档
├── index.ts                 # 组件导出文件
├── types.ts                 # TypeScript类型定义
├── useAuthorization.ts      # 授权逻辑Composable（可选）
├── BatchAuthDialog.vue      # 批量授权对话框组件
└── SingleAuthDialog.vue     # 单个授权对话框组件
```

## 🚀 快速开始

### 1. 导入组件

```typescript
import { BatchAuthDialog, SingleAuthDialog } from '@/components/Authorization';
```

### 2. 基本使用

```vue
<template>
  <!-- 批量授权对话框 -->
  <BatchAuthDialog
    v-model:visible="batchAuthDialog.visible"
    :title="batchAuthDialog.title"
    :batch-auth-form="batchAuthForm"
    :dept-options="deptOptions"
    :user-options="userOptions"
    :button-loading="buttonLoading"
    @submit="submitBatchAuth"
    @cancel="cancelBatchAuth"
    @user-filter="handleUserFilter"
    @department-filter="handleDepartmentFilter"
  />

  <!-- 单个授权对话框 -->
  <SingleAuthDialog
    v-model:visible="authDialog.visible"
    :title="authDialog.title"
    entity-name="应用"
    :auth-form="authForm"
    :dept-options="deptOptions"
    :user-options="userOptions"
    :button-loading="buttonLoading"
    @submit="submitAuth"
    @cancel="cancelAuth"
    @user-filter="handleUserFilter"
    @department-filter="handleDepartmentFilter"
  />
</template>
```

## 📋 API 文档

### BatchAuthDialog 组件

#### Props

| 属性 | 类型 | 必填 | 默认值 | 说明 |
|------|------|------|--------|------|
| `visible` | `boolean` | ✅ | `false` | 对话框显示状态 |
| `title` | `string` | ❌ | `'批量授权'` | 对话框标题 |
| `batchAuthForm` | `BatchAuthFormData` | ✅ | - | 批量授权表单数据 |
| `deptOptions` | `DeptVO[]` | ✅ | - | 部门选项数据 |
| `userOptions` | `UserVO[]` | ✅ | - | 用户选项数据 |
| `buttonLoading` | `boolean` | ❌ | `false` | 按钮加载状态 |

#### Events

| 事件名 | 参数 | 说明 |
|--------|------|------|
| `update:visible` | `(visible: boolean)` | 对话框显示状态变化 |
| `submit` | - | 提交授权 |
| `cancel` | - | 取消授权 |
| `user-filter` | `(value: string, option: any)` | 用户筛选 |
| `department-filter` | `(value: string, option: any)` | 部门筛选 |

### SingleAuthDialog 组件

#### Props

| 属性 | 类型 | 必填 | 默认值 | 说明 |
|------|------|------|--------|------|
| `visible` | `boolean` | ✅ | `false` | 对话框显示状态 |
| `title` | `string` | ❌ | `'单个授权'` | 对话框标题 |
| `entityName` | `string` | ✅ | - | 实体名称（如"应用"、"提示词"等） |
| `authForm` | `AuthFormData` | ✅ | - | 授权表单数据 |
| `deptOptions` | `DeptVO[]` | ✅ | - | 部门选项数据 |
| `userOptions` | `UserVO[]` | ✅ | - | 用户选项数据 |
| `buttonLoading` | `boolean` | ❌ | `false` | 按钮加载状态 |

#### Events

| 事件名 | 参数 | 说明 |
|--------|------|------|
| `update:visible` | `(visible: boolean)` | 对话框显示状态变化 |
| `submit` | - | 提交授权 |
| `cancel` | - | 取消授权 |
| `user-filter` | `(value: string, option: any)` | 用户筛选 |
| `department-filter` | `(value: string, option: any)` | 部门筛选 |

## 🔧 完整集成示例

### 前端集成

#### 1. 页面模板

```vue
<template>
  <div class="app-container">
    <!-- 页面头部按钮 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button 
          v-hasPermi="['your:module:grant']" 
          type="info" 
          plain 
          icon="UserFilled" 
          :disabled="multiple" 
          @click="handleBatchAuth"
        >
          批量授权
        </el-button>
      </el-col>
    </el-row>

    <!-- 数据表格 -->
    <el-table v-loading="loading" :data="dataList" @selection-change="handleSelectionChange">
      <!-- 表格列定义 -->
      <el-table-column type="selection" width="55" align="center" />
      <!-- 其他列... -->
      
      <!-- 操作列 -->
      <el-table-column label="操作" align="center" width="180" fixed="right">
        <template #default="scope">
          <el-tooltip content="授权" placement="top">
            <el-button 
              v-hasPermi="['your:module:grant']" 
              link 
              type="success" 
              icon="UserFilled" 
              @click="handleAuth(scope.row)"
            />
          </el-tooltip>
        </template>
      </el-table-column>
    </el-table>

    <!-- 授权组件 -->
    <BatchAuthDialog
      v-model:visible="batchAuthDialog.visible"
      :title="batchAuthDialog.title"
      :batch-auth-form="batchAuthForm"
      :dept-options="deptOptions"
      :user-options="userOptions"
      :button-loading="buttonLoading"
      @submit="submitBatchAuth"
      @cancel="cancelBatchAuth"
      @user-filter="handleUserFilter"
      @department-filter="handleDepartmentFilter"
    />

    <SingleAuthDialog
      v-model:visible="authDialog.visible"
      :title="authDialog.title"
      entity-name="您的实体名称"
      :auth-form="authForm"
      :dept-options="deptOptions"
      :user-options="userOptions"
      :button-loading="buttonLoading"
      @submit="submitAuth"
      @cancel="cancelAuth"
      @user-filter="handleUserFilter"
      @department-filter="handleDepartmentFilter"
    />
  </div>
</template>
```

#### 2. 页面脚本

```typescript
<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue';
import { BatchAuthDialog, SingleAuthDialog } from '@/components/Authorization';
import { DeptVO } from '@/api/system/dept/types';
import { UserVO } from '@/api/system/user/types';
import api from '@/api/system/user';
import {
  // 导入您的API函数
  listYourData,
  queryYourDepartmentPrivileges,
  queryYourPersonalPrivileges,
  updateYourAuthorization,
  batchAuthYourData
} from '@/api/your/module';

// 基础数据
const loading = ref(false);
const buttonLoading = ref(false);
const dataList = ref([]);
const ids = ref<Array<string | number>>([]);
const multiple = ref(true);

// 对话框状态
const batchAuthDialog = reactive({
  visible: false,
  title: '批量授权'
});

const authDialog = reactive({
  visible: false,
  title: '单个授权'
});

// 表单数据
const batchAuthForm = reactive({
  agentIds: [] as Array<string | number>,
  departmentPrivileges: [] as Array<string | number>,
  personalPrivileges: [] as Array<string | number>
});

const authForm = reactive({
  appCode: '',
  appTitle: '',
  departmentPrivileges: [] as number[],
  personalPrivileges: [] as number[]
});

// 选项数据
const deptOptions = ref<DeptVO[]>([]);
const userOptions = ref<UserVO[]>([]);

// 多选框选中数据
const handleSelectionChange = (selection: any[]) => {
  ids.value = selection.map((item) => item.id);
  multiple.value = !selection.length;
};

// 批量授权
const handleBatchAuth = async () => {
  if (ids.value.length === 0) {
    // 显示错误消息
    return;
  }
  
  await loadDeptAndUserOptions();
  batchAuthForm.agentIds = [...ids.value];
  batchAuthForm.departmentPrivileges = [];
  batchAuthForm.personalPrivileges = [];
  batchAuthDialog.visible = true;
};

const submitBatchAuth = async () => {
  try {
    buttonLoading.value = true;
    await batchAuthYourData(batchAuthForm);
    // 显示成功消息
    batchAuthDialog.visible = false;
    // 刷新列表
  } finally {
    buttonLoading.value = false;
  }
};

const cancelBatchAuth = () => {
  batchAuthDialog.visible = false;
  batchAuthForm.agentIds = [];
  batchAuthForm.departmentPrivileges = [];
  batchAuthForm.personalPrivileges = [];
};

// 单个授权
const handleAuth = async (row: any) => {
  await loadDeptAndUserOptions();
  
  authForm.appCode = row.id.toString();
  authForm.appTitle = row.name || row.title;
  
  try {
    const [deptRes, userRes] = await Promise.all([
      queryYourDepartmentPrivileges(row.id),
      queryYourPersonalPrivileges(row.id)
    ]);
    authForm.departmentPrivileges = deptRes.data || [];
    authForm.personalPrivileges = userRes.data || [];
  } catch (error) {
    console.error('查询权限信息失败:', error);
    authForm.departmentPrivileges = [];
    authForm.personalPrivileges = [];
  }
  
  authDialog.visible = true;
};

const submitAuth = async () => {
  try {
    buttonLoading.value = true;
    await updateYourAuthorization(
      authForm.appCode, 
      authForm.departmentPrivileges, 
      authForm.personalPrivileges
    );
    // 显示成功消息
    authDialog.visible = false;
    // 刷新列表
  } finally {
    buttonLoading.value = false;
  }
};

const cancelAuth = () => {
  authDialog.visible = false;
  authForm.appCode = '';
  authForm.appTitle = '';
  authForm.departmentPrivileges = [];
  authForm.personalPrivileges = [];
};

// 加载部门和用户选项
const loadDeptAndUserOptions = async () => {
  try {
    const [deptRes, userRes] = await Promise.all([
      api.deptTreeSelect(),
      api.listUserBrief()
    ]);
    deptOptions.value = deptRes.data || [];
    userOptions.value = userRes.data || [];
  } catch (error) {
    console.error('加载部门和用户选项失败:', error);
  }
};

// 过滤函数
const handleDepartmentFilter = (value: string, option: any) => {
  if (value) {
    return option.props.label.toLowerCase().indexOf(value.toLowerCase()) !== -1;
  }
  return true;
};

const handleUserFilter = (value: string, option: any) => {
  return option.props.label.toLowerCase().indexOf(value.toLowerCase()) !== -1;
};

onMounted(() => {
  // 初始化数据加载
});
</script>
```

### 后端集成

#### 1. 控制器继承

```java
@RestController
@RequestMapping("/your/module")
public class YourController extends BaseAuthorizationController<YourAuthorizationService> {
    
    @Autowired
    private YourService yourService;
    
    // 您的其他业务方法...
    
    @Override
    @SaCheckPermission("your:module:grant")
    @PutMapping("/auth")
    public R<Void> updateAuthorization(@RequestParam String appCode,
                                     @RequestParam(required = false) List<String> departmentPrivileges,
                                     @RequestParam(required = false) List<String> personalPrivileges) {
        return super.updateAuthorization(appCode, departmentPrivileges, personalPrivileges);
    }
    
    @Override
    @SaCheckPermission("your:module:grant")
    @PutMapping("/batch")
    public R<Void> batchAuthorization(@RequestBody BatchAuthRequest request) {
        return super.batchAuthorization(request);
    }
}
```

#### 2. 授权服务实现

```java
@Service
public class YourAuthorizationService extends AbstractAuthorizationService {
    
    @Autowired
    private YourMapper yourMapper;
    
    @Override
    public String getAppType() {
        return AppPrivilegeService.APP_TYPE_YOUR_MODULE; // 定义您的应用类型常量
    }
    
    @Override
    public List<String> getAppCodesByIds(List<String> ids) {
        // 根据ID列表获取应用编码列表
        return yourMapper.selectAppCodesByIds(ids);
    }
    
    @Override
    public AuthorizationInfo queryAuthorizationInfo(String appCode) {
        // 查询指定应用的授权信息
        return yourMapper.selectAuthorizationInfo(appCode);
    }
}
```

#### 3. API接口定义

```typescript
// your-module/index.ts
import request from '@/utils/request';
import { AxiosPromise } from 'axios';

/**
 * 查询部门权限
 */
export const queryYourDepartmentPrivileges = (appCode: string): AxiosPromise<number[]> => {
  return request({
    url: `/your/module/departments/${appCode}`,
    method: 'get'
  });
};

/**
 * 查询个人权限
 */
export const queryYourPersonalPrivileges = (appCode: string): AxiosPromise<number[]> => {
  return request({
    url: `/your/module/users/${appCode}`,
    method: 'get'
  });
};

/**
 * 单个授权
 */
export const updateYourAuthorization = (
  appCode: string, 
  departmentPrivileges?: number[], 
  personalPrivileges?: number[]
) => {
  const params = new URLSearchParams();
  if (departmentPrivileges && departmentPrivileges.length > 0) {
    departmentPrivileges.forEach((id) => params.append('departmentPrivileges', id.toString()));
  }
  if (personalPrivileges && personalPrivileges.length > 0) {
    personalPrivileges.forEach((id) => params.append('personalPrivileges', id.toString()));
  }
  params.append('appCode', appCode);
  
  return request({
    url: `/your/module/auth`,
    method: 'put',
    params: params
  });
};

/**
 * 批量授权
 */
export const batchAuthYourData = (data: any) => {
  return request({
    url: '/your/module/batch',
    method: 'put',
    data: data
  });
};
```

## 📝 类型定义

```typescript
// 批量授权表单数据
export interface BatchAuthFormData {
  agentIds: Array<string | number>;
  departmentPrivileges: Array<string | number>;
  personalPrivileges: Array<string | number>;
}

// 单个授权表单数据
export interface AuthFormData {
  appCode: string;
  appTitle: string;
  departmentPrivileges: number[];
  personalPrivileges: number[];
}

// 部门数据
export interface DeptVO {
  id: number;
  label: string;
  children?: DeptVO[];
}

// 用户数据
export interface UserVO {
  userId: number;
  userName: string;
  nickName: string;
}
```

## ✅ 权限配置

确保在系统中配置相应的权限标识：

- `your:module:grant` - 授权管理权限

## 🎯 已集成的页面

以下页面已成功集成通用授权组件：

1. **提示词管理** (`/client/prompt/index.vue`) - 权限：`client:prompt:grant`
2. **Agent App管理** (`/agent/agentapp/index.vue`) - 权限：`agent:manage:grant`
3. **Dify管理** (`/agent/dify-manage/index.vue`) - 权限：`agent:manage:grant`
4. **MCP Server管理** (`/client/mcpserver/index.vue`) - 权限：`client:mcpserver:grant`

## 🔄 更新日志

- **v1.0.0** - 初始版本，包含批量授权和单个授权组件
- **v1.1.0** - 修复Vue 3 v-model绑定问题，优化组件结构
- **v1.2.0** - 完善类型定义，增加完整集成文档

## 🤝 贡献指南

1. 保持组件的通用性，避免业务逻辑耦合
2. 遵循Vue 3 Composition API最佳实践
3. 确保TypeScript类型安全
4. 添加适当的注释和文档

## 📞 支持

如有问题或建议，请联系开发团队或提交Issue。
