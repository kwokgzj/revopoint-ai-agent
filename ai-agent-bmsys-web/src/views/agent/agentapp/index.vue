<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="APPID" prop="appId">
              <el-input v-model="queryParams.appId" placeholder="请输入APPID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <!-- <el-form-item label="APP秘钥" prop="appSecret">
              <el-input v-model="queryParams.appSecret" placeholder="请输入APP秘钥" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="Jwt公钥" prop="appJwtPubKey">
              <el-input v-model="queryParams.appJwtPubKey" placeholder="请输入Jwt公钥" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="Jwt私钥" prop="appJwtPrivKey">
              <el-input v-model="queryParams.appJwtPrivKey" placeholder="请输入Jwt私钥" clearable @keyup.enter="handleQuery" />
            </el-form-item> -->
            <el-form-item label="名称" prop="title">
              <el-input v-model="queryParams.title" placeholder="请输入名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="描述" prop="description">
              <el-input v-model="queryParams.description" placeholder="请输入描述" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="链接" prop="url">
              <el-input v-model="queryParams.url" placeholder="请输入链接" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="类型" prop="type">
              <el-select v-model="queryParams.type" placeholder="请选择类型">
                <el-option label="链接" value="link" />
              </el-select>
            </el-form-item>
            <el-form-item label="状态" prop="status">
              <el-select v-model="queryParams.status" placeholder="请选择状态">
                <el-option label="正常" value="N" />
                <el-option label="禁用" value="D" />
              </el-select>
            </el-form-item>
            <!-- <el-form-item label="token传递的参数名，默认client_token" prop="tokenParamKey">
              <el-input
                v-model="queryParams.tokenParamKey"
                placeholder="请输入token传递的参数名，默认client_token"
                clearable
                @keyup.enter="handleQuery"
              />
            </el-form-item> -->
            <el-form-item label="创建日期" style="width: 308px">
              <el-date-picker
                v-model="dateRangeCreateTime"
                value-format="YYYY-MM-DD HH:mm:ss"
                type="daterange"
                range-separator="-"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                :default-time="[new Date(2000, 1, 1, 0, 0, 0), new Date(2000, 1, 1, 23, 59, 59)]"
              />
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
            <el-button v-hasPermi="['system:agentapp:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['agent:manage:grant']" type="primary" plain icon="User" :disabled="multiple" @click="handleBatchAuth"
              >批量授权</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:agentapp:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <!-- <el-col :span="1.5">
            <el-button v-hasPermi="['system:agentapp:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>
          </el-col> -->
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="agentappList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <!-- <el-table-column v-if="true" label="主键ID" align="center" prop="id" /> -->
        <el-table-column label="APPID" align="center" prop="appId" width="180" />
        <el-table-column label="logo" align="center" prop="logo" width="100">
          <template #default="scope">
            <image-preview :src="scope.row.logo" :width="50" :height="50" />
          </template>
        </el-table-column>
        <el-table-column label="名称" align="center" prop="title" />
        <el-table-column label="描述" align="center" prop="description" :show-overflow-tooltip="true" />
        <el-table-column label="链接" align="center" prop="url" width="180" :show-overflow-tooltip="true" />
        <el-table-column label="类型" align="center" prop="type" width="80">
          <template #default="scope">
            <el-tag v-if="scope.row.type === 'link'" type="success" size="small">链接</el-tag>
            <el-tag v-else type="warning" size="small">未知</el-tag>
          </template>
        </el-table-column>
        <!-- <el-table-column label="logo" align="center" prop="logo" width="100">
          <template #default="scope">
            <image-preview :src="scope.row.logo" :width="50" :height="50" />
          </template>
        </el-table-column> -->
        <el-table-column label="备注" align="center" prop="remark" width="80" :show-overflow-tooltip="true" />
        <el-table-column label="状态" align="center" prop="status" width="80">
          <template #default="scope">
            <el-tag v-if="scope.row.status === 'N'" type="success" size="small">正常</el-tag>
            <el-tag v-else-if="scope.row.status === 'D'" type="danger" size="small">禁用</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="身份参数" align="center" prop="tokenParamKey" width="80" :show-overflow-tooltip="true" />
        <el-table-column label="创建日期" align="center" prop="createTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="APP秘钥" align="center" prop="appSecret" width="80">
          <template #default="scope">
            <el-tooltip :content="scope.row.appSecret" placement="top">
              <el-button type="text" @click="copy(scope.row.appSecret)">复制</el-button>
            </el-tooltip>
          </template>
        </el-table-column>
        <el-table-column label="Jwt公钥" align="center" prop="appJwtPubKey" width="80">
          <template #default="scope">
            <el-tooltip :content="scope.row.appJwtPubKey" placement="top">
              <el-button type="text" @click="copy(scope.row.appJwtPubKey)">复制</el-button>
            </el-tooltip>
          </template>
        </el-table-column>
        <!-- <el-table-column label="Jwt私钥" align="center" prop="appJwtPrivKey" width="80">
          <template #default="scope">
            <el-tooltip :content="scope.row.appJwtPrivKey" placement="top">
              <el-button type="text" @click="copy(scope.row.appJwtPrivKey)">复制</el-button>
            </el-tooltip>
          </template>
        </el-table-column> -->
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="120">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['system:agentapp:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="授权" placement="top">
              <el-button v-hasPermi="['agent:manage:grant']" link type="success" icon="User" @click="handleAuth(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['system:agentapp:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <!-- 添加或修改通用智能体APP对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="agentappFormRef" :model="form" :rules="rules" label-width="80px">
        <template v-if="dialog.title.includes('修改')">
          <el-form-item label="APPID" prop="appId">
            <el-input v-model="form.appId" :disabled="true" placeholder="请输入APPID" />
          </el-form-item>
        </template>
        <el-form-item label="名称" prop="title">
          <el-input v-model="form.title" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入描述" />
        </el-form-item>
        <el-form-item label="链接" prop="url">
          <el-input v-model="form.url" placeholder="请输入链接" />
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择类型">
            <el-option label="链接" value="link"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="logo" prop="logo">
          <image-upload v-model="form.logo" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio value="N">正常</el-radio>
            <el-radio value="D">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="!dialog.title.includes('修改')" label="token参数名" prop="tokenParamKey">
          <el-input v-model="form.tokenParamKey" placeholder="请输入token传递的参数名" />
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

<script setup name="Agentapp" lang="ts">
import {
  listAgentapp,
  getAgentapp,
  delAgentapp,
  addAgentapp,
  updateAgentapp,
  generateJwtKeyPair,
  batchAuthAgent,
  queryDepartmentPrivileges,
  queryPersonalPrivileges,
  updateAuthorization
} from '@/api/system/agentapp';
import { AgentappVO, AgentappQuery, AgentappForm } from '@/api/system/agentapp/types';
import useClipboard from 'vue-clipboard3';

import { DeptVO } from '@/api/system/dept/types';
import { UserVO } from '@/api/system/user/types';
import api from '@/api/system/user';
import { t } from 'vxe-table';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const agentappList = ref<AgentappVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const dateRangeCreateTime = ref<[DateModelType, DateModelType]>(['', '']);

const queryFormRef = ref<ElFormInstance>();
const agentappFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const deptOptions = ref<DeptVO[]>([]);
const userOptions = ref<UserVO[]>([]);
const singleDialog = reactive<DialogOption>({
  visible: false,
  title: ''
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
  title: '应用授权'
});

const authForm = reactive({
  appCode: '',
  appTitle: '',
  departmentPrivileges: [] as Array<string | number>,
  personalPrivileges: [] as Array<string | number>
});

const authFormRef = ref<ElFormInstance>();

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
const handleAuth = async (row: AgentappVO) => {
  authForm.appCode = row.appId;
  authForm.appTitle = row.title;

  // 查询当前应用的权限信息
  try {
    const [deptRes, userRes] = await Promise.all([queryDepartmentPrivileges(row.appId), queryPersonalPrivileges(row.appId)]);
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
    await updateAuthorization(authForm.appCode, authForm.departmentPrivileges, authForm.personalPrivileges);
    proxy?.$modal.msgSuccess('授权成功');
    authDialog.visible = false;
    await getList();
  } catch (error) {
    console.error('授权失败:', error);
  } finally {
    buttonLoading.value = false;
  }
};

const initFormData: AgentappForm = {
  id: undefined,
  appId: undefined,
  appSecret: undefined,
  appJwtPubKey: undefined,
  appJwtPrivKey: undefined,
  title: undefined,
  description: undefined,
  url: undefined,
  type: undefined,
  logo: undefined,
  remark: undefined,
  status: undefined,
  tokenParamKey: undefined,
  createTime: undefined
};
const data = reactive<PageData<AgentappForm, AgentappQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 50,
    appId: undefined,
    appSecret: undefined,
    appJwtPubKey: undefined,
    appJwtPrivKey: undefined,
    title: undefined,
    description: undefined,
    url: undefined,
    type: undefined,
    logo: undefined,
    status: undefined,
    tokenParamKey: undefined,
    params: {
      createTime: undefined
    }
  },
  rules: {
    // id: [{ required: true, message: '主键ID不能为空', trigger: 'blur' }],
    // appId: [{ required: true, message: 'APPID不能为空', trigger: 'blur' }],
    // appSecret: [{ required: true, message: 'APP秘钥不能为空', trigger: 'blur' }],
    // appJwtPubKey: [{ required: true, message: 'Jwt公钥不能为空', trigger: 'blur' }],
    // appJwtPrivKey: [{ required: true, message: 'Jwt私钥不能为空', trigger: 'blur' }],
    title: [{ required: true, message: '名称不能为空', trigger: 'blur' }],
    description: [{ required: true, message: '描述不能为空', trigger: 'blur' }],
    url: [{ required: true, message: '链接不能为空', trigger: 'blur' }],
    type: [{ required: true, message: '类型不能为空', trigger: 'blur' }],
    status: [{ required: true, message: '状态，不能为空', trigger: 'blur' }]
    // tokenParamKey: [{ required: true, message: 'token传递的参数名，默认client_token不能为空', trigger: 'blur' }]
  }
});

const { toClipboard } = useClipboard();
const copy = async (text: string) => {
  try {
    await toClipboard(text);
    console.log('Copied to clipboard');
    proxy?.$modal.msgSuccess('复制成功');
  } catch (e) {
    console.error(e);
    proxy?.$modal.msgError('复制失败');
  }
};

const { queryParams, form, rules } = toRefs(data);

/** 查询通用智能体APP列表 */
const getList = async () => {
  loading.value = true;
  queryParams.value.params = {};
  proxy?.addDateRange(queryParams.value, dateRangeCreateTime.value, 'CreateTime');
  const res = await listAgentapp(queryParams.value);
  agentappList.value = res.rows;
  total.value = res.total;
  loading.value = false;
};
/** 生成Jwt公钥和私钥 */
const generateKeyPair = async () => {
  const res = await generateJwtKeyPair();
  form.value.appJwtPubKey = res.data.publicKey;
  form.value.appJwtPrivKey = res.data.privateKey;
};

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
};

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  agentappFormRef.value?.resetFields();
};

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

/** 重置按钮操作 */
const resetQuery = () => {
  dateRangeCreateTime.value = ['', ''];
  queryFormRef.value?.resetFields();
  handleQuery();
};

/** 多选框选中数据 */
const handleSelectionChange = (selection: AgentappVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加通用智能体APP';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: AgentappVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getAgentapp(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改通用智能体APP';
};

/** 提交按钮 */
const submitForm = () => {
  agentappFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateAgentapp(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addAgentapp(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: AgentappVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除通用智能体APP编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delAgentapp(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'system/agentapp/export',
    {
      ...queryParams.value
    },
    `agentapp_${new Date().getTime()}.xlsx`
  );
};

onMounted(async () => {
  getList();
  getDeptTreeSelect();
  getUserListSelect();
});
</script>
