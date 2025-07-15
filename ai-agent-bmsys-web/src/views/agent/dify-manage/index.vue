<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="工作空间" prop="workspace">
              <el-select v-model="currentWorkspace" placeholder="请选择工作空间">
                <el-option v-for="item in workspaceList" :key="item.id" :label="item.name" :value="item.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="代码" prop="appCode">
              <el-input v-model="queryParams.appCode" placeholder="请输入智能体代码" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="名称" prop="title">
              <el-input v-model="queryParams.title" placeholder="请输入智能体名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="描述" prop="description">
              <el-input v-model="queryParams.description" placeholder="请输入智能体描述" clearable @keyup.enter="handleQuery" />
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
            <el-button v-hasPermi="['agent:difymanage:sync']" type="warning" plain icon="Refresh" @click="handleSync">同步</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['agent:manage:grant']" type="primary" plain icon="User" :disabled="multiple" @click="handleBatchAuth"
              >批量授权</el-button
            >
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="agentList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="false" label="主键ID" align="center" prop="id" />
        <el-table-column label="代码" width="220" align="center" prop="appCode" />
        <el-table-column label="名称" width="220" align="center" prop="title" />
        <el-table-column label="描述" align="center" prop="description" :show-overflow-tooltip="true" />
        <el-table-column label="类型" align="center" prop="mode" />
        <el-table-column label="状态" align="center" prop="status">
          <template #default="scope">
            <el-tag v-if="scope.row.status === 'N'" type="success" size="small">正常</el-tag>
            <el-tag v-else-if="scope.row.status === 'D'" type="danger" size="small">禁用</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="更新时间" align="center" prop="updatedTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.updatedTime, '{y}-{m}-{d} {h}:{m}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['agent:difymanage:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="授权" placement="top">
              <el-button v-hasPermi="['agent:manage:grant']" link type="success" icon="User" @click="handleAuth(scope.row)"></el-button>
            </el-tooltip>
            <!-- <el-tooltip content="预览" placement="top">
              <el-button v-hasPermi="['agent:difymanage:edit']" link type="primary" icon="ChatLineRound" @click="handleAgentClick(scope.row)"></el-button>
            </el-tooltip> -->
            <!-- <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['agent:difymanage:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip> -->
          </template>
        </el-table-column>
      </el-table>

      <pagination
        v-show="total > 0"
        v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize"
        :page-sizes="[100, 200, 300, 400]"
        :total="total"
        @pagination="getList"
      />
    </el-card>
    <!-- 添加或修改智能体APP管理对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="agentFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="名称" prop="title">
          <el-input v-model="form.title" disabled placeholder="请输入智能体名称" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio value="N" size="large">启用</el-radio>
            <el-radio value="D" size="large">禁用</el-radio>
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
          <el-tree-select
            v-model="batchAuthForm.departmentPrivileges"
            multiple
            :data="deptOptions"
            :props="{ value: 'id', label: 'label', children: 'children' }"
            value-key="id"
            placeholder="请选择归属部门"
            check-strictly
            filterable
            @filter-method="handleDepartmentFilter"
          />
        </el-form-item>
        <el-form-item label="个人权限" prop="personalPrivileges">
          <el-select v-model="batchAuthForm.personalPrivileges" filterable multiple placeholder="请选择用户" @filter-method="handleUserFilter">
            <el-option v-for="item in userOptions" :key="item.userId" :label="`${item.nickName}（${item.userName}）`" :value="item.userId" />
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
        <el-form-item label="应用名称">
          <el-input v-model="authForm.appTitle" disabled />
        </el-form-item>
        <el-form-item label="部门权限" prop="departmentPrivileges">
          <el-tree-select
            v-model="authForm.departmentPrivileges"
            multiple
            :data="deptOptions"
            :props="{ value: 'id', label: 'label', children: 'children' }"
            value-key="id"
            placeholder="请选择归属部门"
            check-strictly
            filterable
            @filter-method="handleDepartmentFilter"
          />
        </el-form-item>
        <el-form-item label="个人权限" prop="personalPrivileges">
          <el-select v-model="authForm.personalPrivileges" filterable multiple placeholder="请选择用户" @filter-method="handleUserFilter">
            <el-option v-for="item in userOptions" :key="item.userId" :label="`${item.nickName}（${item.userName}）`" :value="item.userId" />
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

<script setup name="Agent" lang="ts">
import {
  listAgent,
  getAgent,
  delAgent,
  addAgent,
  updateAgent,
  listWorkspace,
  syncApp,
  batchAuthAgent,
  queryDifyDepartmentPrivileges,
  queryDifyPersonalPrivileges,
  updateDifyAuthorization
} from '@/api/system/agent';
import { AgentVO, AgentQuery, AgentForm, Workspace } from '@/api/system/agent/types';
import { DeptVO } from '@/api/system/dept/types';
import { UserVO } from '@/api/system/user/types';
import api from '@/api/system/user';
const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const workspaceList = ref<Workspace[]>([]);
const currentWorkspace = ref<string>('');
const agentList = ref<AgentVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const dateRangeCreateTime = ref<[DateModelType, DateModelType]>(['', '']);
const dateRangeUpdatedTime = ref<[DateModelType, DateModelType]>(['', '']);

const queryFormRef = ref<ElFormInstance>();
const agentFormRef = ref<ElFormInstance>();

const deptOptions = ref<DeptVO[]>([]);
const userOptions = ref<UserVO[]>([]);
const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: AgentForm = {
  id: undefined,
  appId: undefined,
  appCode: undefined,
  workspace: undefined,
  title: undefined,
  description: undefined,
  status: undefined,
  createTime: undefined,
  updatedTime: undefined
};
const data = reactive<PageData<AgentForm, AgentQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 100,
    appCode: undefined,
    workspace: undefined,
    title: undefined,
    description: undefined,
    status: undefined,
    params: {}
  },
  rules: {
    appId: [{ required: true, message: '智能体ID不能为空', trigger: 'blur' }],
    appCode: [{ required: true, message: '聊天页面Code不能为空', trigger: 'blur' }],
    workspace: [{ required: true, message: '工作空间ID不能为空', trigger: 'change' }],
    title: [{ required: true, message: '智能体名称不能为空', trigger: 'blur' }],
    status: [{ required: true, message: '智能体状态，N-正常，D-禁用不能为空', trigger: 'change' }]
  }
});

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
  title: '单个授权'
});

const authForm = reactive({
  appId: undefined,
  appTitle: undefined,
  departmentPrivileges: [] as Array<string | number>,
  personalPrivileges: [] as Array<string | number>
});

const authFormRef = ref<ElFormInstance>();
/**
 * 组件主入口
 * @description 包含组件模板、逻辑和样式
 * @prop {String} title - 组件标题
 * @prop {Number} count - 初始计数值
 * @emits update:count - 当计数值变化时触发
 */

const { queryParams, form, rules } = toRefs(data);

/** 查询工作空间列表 */
const getWorkSpaceList = async () => {
  loading.value = true;
  const res = await listWorkspace();
  workspaceList.value = res.data;
  currentWorkspace.value = res.data[0].id;
  queryParams.value.workspace = currentWorkspace.value;
  // console.log('workspaceList', workspaceList);
  loading.value = false;
};

/** 查询智能体APP管理列表 */
const getList = async () => {
  loading.value = true;
  queryParams.value.params = {};
  proxy?.addDateRange(queryParams.value, dateRangeCreateTime.value, 'CreateTime');
  proxy?.addDateRange(queryParams.value, dateRangeUpdatedTime.value, 'UpdatedTime');
  const res = await listAgent(queryParams.value);
  agentList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};

/** 查询部门下拉树结构 */
const getDeptTreeSelect = async () => {
  const res = await api.deptTreeSelect();
  deptOptions.value = res.data;
};

/** 查询部门下拉树结构 */
const getUserListSelect = async () => {
  const res = await api.listUserBrief();
  userOptions.value = res.data;
};

async function handleDeptChange(value: number | string) {
  console.log('handleDeptChange', value);
}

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

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  agentFormRef.value?.resetFields();
};

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.workspace = currentWorkspace.value;
  queryParams.value.pageNum = 1;
  getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  dateRangeCreateTime.value = ['', ''];
  dateRangeUpdatedTime.value = ['', ''];
  queryFormRef.value?.resetFields();
  handleQuery();
};

/** 多选框选中数据 */
const handleSelectionChange = (selection: AgentVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加智能体';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: AgentVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getAgent(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改智能体';
};

/** 提交按钮 */
const submitForm = () => {
  agentFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateAgent(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addAgent(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: AgentVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除智能体APP管理编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delAgent(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

const handleSync = async () => {
  await proxy?.$modal.confirm('是否确认同步智能体数据？').finally(() => (loading.value = false));
  await syncApp(currentWorkspace.value);
  await proxy?.$modal.msgSuccess('同步成功');
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'system/agent/export',
    {
      ...queryParams.value
    },
    `agent_${new Date().getTime()}.xlsx`
  );
};

/**
 * 跳转到智能体聊天页面
 */
const handleAgentClick = (item: AgentVO) => {
  // 改为使用智能体的实际ID而非随机数
  proxy?.$tab.openPage(`/agent-chat/${item.appCode}`, `${item.title}`);
};

/** 批量授权按钮操作 */
const handleBatchAuth = () => {
  if (ids.value.length === 0) {
    proxy?.$modal.msgError('请选择需要授权的智能体');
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
    await batchAuthAgent(batchAuthForm);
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
const handleAuth = async (row?: AgentVO) => {
  if (!row) {
    proxy?.$modal.msgError('请选择需要授权的智能体');
    return;
  }
  authForm.appId = row.id;
  authForm.appTitle = row.title;

  // 查询当前应用的权限信息
  try {
    const [deptRes, userRes] = await Promise.all([queryDifyDepartmentPrivileges(row.appCode), queryDifyPersonalPrivileges(row.appCode)]);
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
  authForm.appId = undefined;
  authForm.appTitle = undefined;
  authForm.departmentPrivileges = [];
  authForm.personalPrivileges = [];
};

/** 提交单个授权 */
const submitAuth = async () => {
  buttonLoading.value = true;
  try {
    // 获取当前选中的智能体信息
    const selectedAgent = agentList.value.find((agent) => agent.id === authForm.appId);
    if (!selectedAgent) {
      proxy?.$modal.msgError('未找到选中的智能体');
      return;
    }

    await updateDifyAuthorization(selectedAgent.appCode, authForm.departmentPrivileges, authForm.personalPrivileges);
    proxy?.$modal.msgSuccess('单个授权成功');
    authDialog.visible = false;
    await getList();
  } catch (error) {
    console.error('单个授权失败:', error);
  } finally {
    buttonLoading.value = false;
  }
};

onMounted(async () => {
  await getWorkSpaceList();
  getList();
  getDeptTreeSelect();
  getUserListSelect();
});
</script>
