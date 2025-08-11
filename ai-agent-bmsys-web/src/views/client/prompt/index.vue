<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="标题" prop="title">
              <el-input v-model="queryParams.title" placeholder="请输入提示词标题" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="描述" prop="description">
              <el-input v-model="queryParams.description" placeholder="请输入描述" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="内容" prop="systemPrompt">
              <el-input v-model="queryParams.systemPrompt" placeholder="请输入提示词内容" clearable
                @keyup.enter="handleQuery" />
            </el-form-item>
            <!-- <el-form-item label="推荐模型ID" prop="model">
              <el-input v-model="queryParams.model" placeholder="请输入推荐模型ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="推荐温度值" prop="temperature">
              <el-input v-model="queryParams.temperature" placeholder="请输入推荐温度值" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="topP参数" prop="topP">
              <el-input v-model="queryParams.topP" placeholder="请输入topP参数" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="频率惩罚" prop="frequencyPenalty">
              <el-input v-model="queryParams.frequencyPenalty" placeholder="请输入频率惩罚" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="存在惩罚" prop="presencePenalty">
              <el-input v-model="queryParams.presencePenalty" placeholder="请输入存在惩罚" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="是否开启联网搜索" prop="searchMode">
              <el-input v-model="queryParams.searchMode" placeholder="请输入是否开启联网搜索" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="mcp服务ID数组" prop="mcpServers">
              <el-input v-model="queryParams.mcpServers" placeholder="请输入mcp服务ID数组" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="排序，越小越靠前" prop="sortOrder">
              <el-input v-model="queryParams.sortOrder" placeholder="请输入排序，越小越靠前" clearable @keyup.enter="handleQuery" />
            </el-form-item> -->
            <!-- 通过tags标签多选查询 -->
            <el-form-item label="标签" prop="tags">
              <el-select v-model="queryParams.tags" placeholder="请选择标签" multiple clearable>
                <el-option v-for="tag in prompttagList" :key="tag.id" :label="tag.tagName" :value="tag.id" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="never">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:prompt:add']" type="primary" plain icon="Plus"
              @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:prompt:edit']" type="success" plain icon="Edit" :disabled="single"
              @click="handleUpdate()">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:prompt:grant']" type="primary" plain icon="User" :disabled="multiple"
              @click="handleBatchAuth">批量授权</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:prompt:remove']" type="danger" plain icon="Delete" :disabled="multiple"
              @click="handleDelete()">删除</el-button>
          </el-col>
          <!-- <el-col :span="1.5">
            <el-button v-hasPermi="['client:prompt:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>
          </el-col> -->
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="promptList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <!-- <el-table-column v-if="true" label="ID" align="center" prop="id" /> -->
        <el-table-column label="标题" align="center" prop="title" />
        <el-table-column label="描述" align="center" prop="description" :show-overflow-tooltip="true" width="120" />
        <!-- <el-table-column label="提示词内容" align="center" prop="systemPrompt" /> -->
        <el-table-column label="默认模型" align="center" prop="model">
          <template #default="scope">
            {{ getModelDisplayName(scope.row.model) }}
          </template>
        </el-table-column>
        <el-table-column label="推荐温度值" align="center" prop="temperature" />
        <el-table-column label="MCP服务" align="center" prop="mcpServers" :show-overflow-tooltip="true" width="150">
          <template #default="scope">
            {{ getMcpServerDisplayNames(scope.row.mcpServers) }}
          </template>
        </el-table-column>
        <el-table-column label="标签" align="center" prop="tags" :show-overflow-tooltip="true" width="120">
          <template #default="scope">
            {{ getTagDisplayNames(scope.row.tags) }}
          </template>
        </el-table-column>
        <!-- <el-table-column label="topP参数" align="center" prop="topP" />
        <el-table-column label="频率惩罚" align="center" prop="frequencyPenalty" />
        <el-table-column label="存在惩罚" align="center" prop="presencePenalty" /> -->
        <el-table-column label="是否开启联网搜索" align="center" prop="searchMode">
          <template #default="scope">
            {{ scope.row.searchMode === 'Y' ? '开启' : '不开启' }}
          </template>
        </el-table-column>
        <el-table-column label="排序" align="center" prop="sortOrder" />
        <el-table-column label="状态" align="center" prop="status">
          <template #default="scope">
            <el-tag :type="scope.row.status === 'N' ? 'success' : 'danger'">{{ scope.row.status === 'N' ? '正常' : '禁用'
              }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['client:prompt:edit']" link type="primary" icon="Edit"
                @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="授权" placement="top">
              <el-button v-hasPermi="['client:prompt:grant']" link type="success" icon="User"
                @click="handleAuth(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['client:prompt:remove']" link type="primary" icon="Delete"
                @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize"
        :total="total" @pagination="getList" />
    </el-card>
    <!-- 添加或修改提示词模版对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="promptFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入提示词标题" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="内容" prop="systemPrompt">
          <el-input v-model="form.systemPrompt" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="推荐模型" prop="model">
          <el-select v-model="form.model" placeholder="请选择推荐模型" clearable style="width: 100%">
            <el-option v-for="model in modelList" :key="model.name" :label="model.displayName" :value="model.name" />
          </el-select>
        </el-form-item>
        <el-form-item label="温度值" prop="temperature">
          <el-input v-model="form.temperature" type="number" min="0" max="1" step="0.1" placeholder="请输入推荐温度值" />
        </el-form-item>
        <el-form-item label="topP参数" prop="topP">
          <el-input v-model="form.topP" type="number" min="0" max="1" step="0.1" placeholder="请输入topP参数" />
        </el-form-item>
        <el-form-item label="频率惩罚" prop="frequencyPenalty">
          <el-input v-model="form.frequencyPenalty" type="number" min="0" max="1" step="0.1" placeholder="请输入频率惩罚" />
        </el-form-item>
        <el-form-item label="存在惩罚" prop="presencePenalty">
          <el-input v-model="form.presencePenalty" type="number" min="0" max="1" step="0.1" placeholder="请输入存在惩罚" />
        </el-form-item>
        <el-form-item label="联网搜索" prop="searchMode">
          <!-- <el-input v-model="form.searchMode" placeholder="请输入是否开启联网搜索" /> -->
          <el-radio-group v-model="form.searchMode">
            <el-radio label="Y">开启</el-radio>
            <el-radio label="N">不开启</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="MCP服务" prop="mcpServers">
          <el-select v-model="mcpServerArray" placeholder="请选择需要开启MCP服务" multiple clearable style="width: 100%">
            <el-option v-for="server in mcpServerList" :key="server.name" :label="server.displayName"
              :value="server.name" />
          </el-select>
          <!-- 加上提示 -->
          <span>用户使用时，只会开启具备相应权限的MCP Server</span>
        </el-form-item>
        <el-form-item label="标签" prop="tags">
          <el-select v-model="form.tags" placeholder="请选择标签" multiple clearable style="width: 100%">
            <el-option v-for="tag in prompttagList" :key="tag.id" :label="tag.tagName" :value="tag.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="排序" prop="sortOrder">
          <el-input v-model="form.sortOrder" placeholder="请输入排序，数字越小越靠前" />
        </el-form-item>
        <!-- 状态status -->
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="N">正常</el-radio>
            <el-radio label="D">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 批量授权对话框 -->
    <el-dialog v-model="batchAuthDialog.visible" :title="batchAuthDialog.title" width="500px" append-to-body>
      <el-form ref="batchAuthFormRef" :model="batchAuthForm" label-width="80px">
        <el-form-item label="部门权限" prop="departmentPrivileges">
          <el-tree-select v-model="batchAuthForm.departmentPrivileges" multiple :data="deptOptions"
            :props="{ value: 'id', label: 'label', children: 'children' }" value-key="id" placeholder="请选择归属部门"
            check-strictly filterable @filter-method="handleDepartmentFilter" />
        </el-form-item>
        <el-form-item label="个人权限" prop="personalPrivileges">
          <el-select v-model="batchAuthForm.personalPrivileges" filterable multiple placeholder="请选择用户"
            @filter-method="handleUserFilter">
            <el-option v-for="item in userOptions" :key="item.userId" :label="`${item.nickName}（${item.userName}）`"
              :value="item.userId" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitBatchAuth">确 定</el-button>
          <el-button @click="cancelBatchAuth">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 单个授权对话框 -->
    <el-dialog v-model="authDialog.visible" :title="authDialog.title" width="500px" append-to-body>
      <el-form ref="authFormRef" :model="authForm" label-width="80px">
        <el-form-item label="提示词名称">
          <el-input v-model="authForm.appTitle" disabled />
        </el-form-item>
        <el-form-item label="部门权限" prop="departmentPrivileges">
          <el-tree-select v-model="authForm.departmentPrivileges" multiple :data="deptOptions"
            :props="{ value: 'id', label: 'label', children: 'children' }" value-key="id" placeholder="请选择归属部门"
            check-strictly filterable @filter-method="handleDepartmentFilter" />
        </el-form-item>
        <el-form-item label="个人权限" prop="personalPrivileges">
          <el-select v-model="authForm.personalPrivileges" filterable multiple placeholder="请选择用户"
            @filter-method="handleUserFilter">
            <el-option v-for="item in userOptions" :key="item.userId" :label="`${item.nickName}（${item.userName}）`"
              :value="item.userId" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitAuth">确 定</el-button>
          <el-button @click="cancelAuth">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Prompt" lang="ts">
import {
  listPrompt,
  getPrompt,
  delPrompt,
  addPrompt,
  updatePrompt,
  queryPromptDepartmentPrivileges,
  queryPromptPersonalPrivileges,
  updatePromptAuthorization,
  batchAuthPrompt
} from '@/api/client/prompt';
import { listModelAll } from '@/api/client/model';
import { listMcpServerAll } from '@/api/client/mcpserver';
import { listAllPrompttag } from '@/api/client/prompttag';
import { ModelVO } from '@/api/client/model/types';
import { McpServerVO } from '@/api/client/mcpserver/types';
import { PromptVO, PromptQuery, PromptForm } from '@/api/client/prompt/types';
import { PrompttagVO } from '@/api/client/prompttag/types';
import { DeptVO } from '@/api/system/dept/types';
import { UserVO } from '@/api/system/user/types';
import api from '@/api/system/user';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const modelList = ref<ModelVO[]>([]);
const mcpServerList = ref<McpServerVO[]>([]);
const prompttagList = ref<PrompttagVO[]>([]);

const promptList = ref<PromptVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const promptFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const deptOptions = ref<DeptVO[]>([]);
const userOptions = ref<UserVO[]>([]);

const batchAuthDialog = reactive<DialogOption>({
  visible: false,
  title: '批量授权'
});

const batchAuthForm = reactive({
  agentIds: [] as Array<string | number>,
  departmentPrivileges: [] as Array<string | number>,
  personalPrivileges: [] as Array<string | number>
});

const batchAuthFormRef = ref<ElFormInstance>();

const authDialog = reactive<DialogOption>({
  visible: false,
  title: '提示词授权'
});

const authForm = reactive({
  appCode: '',
  appTitle: '',
  departmentPrivileges: [] as Array<string | number>,
  personalPrivileges: [] as Array<string | number>
});

const authFormRef = ref<ElFormInstance>();

const initFormData: PromptForm = {
  id: undefined,
  title: undefined,
  description: undefined,
  systemPrompt: undefined,
  model: undefined,
  temperature: undefined,
  topP: undefined,
  frequencyPenalty: undefined,
  presencePenalty: undefined,
  searchMode: undefined,
  mcpServers: undefined,
  sortOrder: undefined,
  status: undefined,
  tags: []
};

// 添加辅助属性用于多选处理
const mcpServerArray = ref<string[]>([]);
const data = reactive<PageData<PromptForm, PromptQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 50,
    title: undefined,
    description: undefined,
    systemPrompt: undefined,
    model: undefined,
    temperature: undefined,
    topP: undefined,
    frequencyPenalty: undefined,
    presencePenalty: undefined,
    searchMode: undefined,
    mcpServers: undefined,
    sortOrder: undefined,
    status: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '提示词ID，ID编号不能为空', trigger: 'blur' }],
    title: [{ required: true, message: '提示词标题不能为空', trigger: 'blur' }],
    description: [{ required: true, message: '描述不能为空', trigger: 'blur' }],
    systemPrompt: [{ required: true, message: '提示词内容不能为空', trigger: 'blur' }],
    // model: [{ required: true, message: '推荐模型ID不能为空', trigger: 'blur' }],
    // temperature: [{ required: true, message: '推荐温度值不能为空', trigger: 'blur' }],
    // topP: [{ required: true, message: 'topP参数不能为空', trigger: 'blur' }],
    // frequencyPenalty: [{ required: true, message: '频率惩罚不能为空', trigger: 'blur' }],
    // presencePenalty: [{ required: true, message: '存在惩罚不能为空', trigger: 'blur' }],
    searchMode: [{ required: true, message: '是否开启联网搜索不能为空', trigger: 'blur' }],
    // mcpServers: [{ required: true, message: 'mcp服务ID数组不能为空', trigger: 'blur' }],
    sortOrder: [{ required: true, message: '排序，越小越靠前不能为空', trigger: 'blur' }],
    status: [{ required: true, message: '状态，N-正常，D-禁用不能为空', trigger: 'change' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 获取模型显示名称 */
const getModelDisplayName = (modelName: string) => {
  if (!modelName) return '-';
  const model = modelList.value.find((item) => item.name === modelName);
  return model ? model.displayName : modelName;
};

/** 获取MCP服务显示名称 */
const getMcpServerDisplayNames = (mcpServers: string) => {
  if (!mcpServers) return '-';
  const serverNames = mcpServers.split(',').filter((item) => item.trim());
  const displayNames = serverNames.map((name) => {
    const server = mcpServerList.value.find((item) => item.name === name.trim());
    return server ? server.displayName : name.trim();
  });
  return displayNames.join(', ');
};

/** 获取标签显示名称 */
const getTagDisplayNames = (tags: string[] | number[] | string) => {
  if (!tags) return '-';

  let tagIds: (string | number)[] = [];

  // 处理不同的数据格式
  if (typeof tags === 'string') {
    // 如果是字符串，按逗号分割
    tagIds = tags
      .split(',')
      .filter((item) => item.trim())
      .map((item) => item.trim());
  } else if (Array.isArray(tags)) {
    // 如果是数组，读取id属性
    tagIds = tags.map((item) => item.id);
  }

  const displayNames = tagIds.map((id) => {
    const tag = prompttagList.value.find((item) => item.id == id);
    return tag ? tag.tagName : id.toString();
  });

  return displayNames.join(', ');
};

/** 查询提示词模版列表 */
const getList = async () => {
  loading.value = true;
  const res = await listPrompt(queryParams.value);
  promptList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  mcpServerArray.value = [];
  promptFormRef.value?.resetFields();
};

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
};

/** 多选框选中数据 */
const handleSelectionChange = (selection: PromptVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加提示词模版';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: PromptVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getPrompt(_id);
  Object.assign(form.value, res.data);

  // 将MCP服务字符串转换为数组
  if (res.data.mcpServers) {
    mcpServerArray.value = res.data.mcpServers.split(',').filter((item) => item.trim());
  } else {
    mcpServerArray.value = [];
  }

  // 处理标签数据转换
  if (res.data.tags) {
    if (typeof res.data.tags === 'string') {
      // 如果是字符串，按逗号分割转为数组
      form.value.tags = res.data.tags
        .split(',')
        .filter((item) => item.trim())
        .map((item) => item.trim());
    } else if (Array.isArray(res.data.tags)) {
      // 如果已经是数组，直接使用
      form.value.tags = res.data.tags.map((item) => item.id);
    }
  } else {
    form.value.tags = [];
  }

  dialog.visible = true;
  dialog.title = '修改提示词模版';
};

/** 提交按钮 */
const submitForm = () => {
  promptFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;

      // 将MCP服务数组转换为字符串
      const submitData = { ...form.value };
      submitData.mcpServers = mcpServerArray.value.join(',');

      if (form.value.id) {
        await updatePrompt(submitData).finally(() => (buttonLoading.value = false));
      } else {
        await addPrompt(submitData).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: PromptVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除提示词模版编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delPrompt(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'client/prompt/export',
    {
      ...queryParams.value
    },
    `prompt_${new Date().getTime()}.xlsx`
  );
};

/** 查询部门下拉树结构 */
const getDeptTreeSelect = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
};

/** 查询用户列表 */
const getUserListSelect = async () => {
  const res = await api.listUserBrief();
  userOptions.value = res.data;
};

/** 过滤用户下拉框数据 */
const handleUserFilter = (value: string, option: any) => {
  return option.props.label.toLowerCase().indexOf(value.toLowerCase()) !== -1;
};

/** 过滤部门树结构的下拉框数据 */
const handleDepartmentFilter = (value: string, option: any) => {
  if (value) {
    return option.props.label.toLowerCase().indexOf(value.toLowerCase()) !== -1;
  } else {
    return true;
  }
};

/** 批量授权按钮操作 */
const handleBatchAuth = () => {
  if (ids.value.length === 0) {
    proxy?.$modal.msgError('请选择需要授权的提示词');
    return;
  }
  batchAuthForm.agentIds = [...ids.value];
  batchAuthForm.departmentPrivileges = [];
  batchAuthForm.personalPrivileges = [];
  batchAuthDialog.visible = true;
};

/** 取消批量授权 */
const cancelBatchAuth = () => {
  batchAuthDialog.visible = false;
  batchAuthForm.agentIds = [];
  batchAuthForm.departmentPrivileges = [];
  batchAuthForm.personalPrivileges = [];
};

/** 提交批量授权 */
const submitBatchAuth = async () => {
  buttonLoading.value = true;
  try {
    await batchAuthPrompt(batchAuthForm);
    proxy?.$modal.msgSuccess('批量授权成功');
    batchAuthDialog.visible = false;
    await getList();
  } catch (error) {
    console.error('批量授权失败:', error);
  } finally {
    buttonLoading.value = false;
  }
};

/** 单个授权按钮操作 */
const handleAuth = async (row: PromptVO) => {
  authForm.appCode = String(row.id);
  authForm.appTitle = row.title;

  // 查询当前提示词的权限信息
  try {
    const [deptRes, userRes] = await Promise.all([
      queryPromptDepartmentPrivileges(String(row.id)),
      queryPromptPersonalPrivileges(String(row.id))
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

/** 取消单个授权 */
const cancelAuth = () => {
  authDialog.visible = false;
  authForm.appCode = '';
  authForm.appTitle = '';
  authForm.departmentPrivileges = [];
  authForm.personalPrivileges = [];
};

/** 提交单个授权 */
const submitAuth = async () => {
  buttonLoading.value = true;
  try {
    await updatePromptAuthorization(authForm.appCode, authForm.departmentPrivileges, authForm.personalPrivileges);
    proxy?.$modal.msgSuccess('授权成功');
    authDialog.visible = false;
    await getList();
  } catch (error) {
    console.error('授权失败:', error);
  } finally {
    buttonLoading.value = false;
  }
};

onMounted(async () => {
  getList();
  getDeptTreeSelect();
  getUserListSelect();
  listModelAll().then((res) => {
    modelList.value = res.data;
    console.log(modelList.value);
  });
  listMcpServerAll().then((res) => {
    mcpServerList.value = res.data;
    console.log(mcpServerList.value);
  });
  listAllPrompttag().then((res) => {
    prompttagList.value = res.data;
    console.log(prompttagList.value);
  });
});
</script>
