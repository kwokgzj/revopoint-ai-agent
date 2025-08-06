<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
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
              <el-input v-model="queryParams.systemPrompt" placeholder="请输入提示词内容" clearable @keyup.enter="handleQuery" />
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
            <el-button v-hasPermi="['client:prompt:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:prompt:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              >修改</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:prompt:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:prompt:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="promptList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <!-- <el-table-column v-if="true" label="ID" align="center" prop="id" /> -->
        <el-table-column label="标题" align="center" prop="title" />
        <el-table-column label="描述" align="center" prop="description" :show-overflow-tooltip="true" width="120" />
        <!-- <el-table-column label="提示词内容" align="center" prop="systemPrompt" /> -->
        <el-table-column label="默认模型" align="center" prop="model" />
        <el-table-column label="推荐温度值" align="center" prop="temperature" />
        <!-- <el-table-column label="topP参数" align="center" prop="topP" />
        <el-table-column label="频率惩罚" align="center" prop="frequencyPenalty" />
        <el-table-column label="存在惩罚" align="center" prop="presencePenalty" />
        <el-table-column label="是否开启联网搜索" align="center" prop="searchMode" />
        <el-table-column label="mcp服务ID数组" align="center" prop="mcpServers" /> -->
        <el-table-column label="排序" align="center" prop="sortOrder" />
        <el-table-column label="状态" align="center" prop="status">
          <template #default="scope">
            <el-tag :type="scope.row.status === 'N' ? 'success' : 'danger'">{{ scope.row.status === 'N' ? '正常' : '禁用' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['client:prompt:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['client:prompt:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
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
          <el-input v-model="form.model" placeholder="请输入推荐模型ID" />
        </el-form-item>
        <el-form-item label="温度值" prop="temperature">
          <el-input v-model="form.temperature" placeholder="请输入推荐温度值" />
        </el-form-item>
        <el-form-item label="topP参数" prop="topP">
          <el-input v-model="form.topP" placeholder="请输入topP参数" />
        </el-form-item>
        <el-form-item label="频率惩罚" prop="frequencyPenalty">
          <el-input v-model="form.frequencyPenalty" placeholder="请输入频率惩罚" />
        </el-form-item>
        <el-form-item label="存在惩罚" prop="presencePenalty">
          <el-input v-model="form.presencePenalty" placeholder="请输入存在惩罚" />
        </el-form-item>
        <el-form-item label="是否开启联网搜索" prop="searchMode">
          <!-- <el-input v-model="form.searchMode" placeholder="请输入是否开启联网搜索" /> -->
          <el-radio-group v-model="form.searchMode">
            <el-radio label="N">否</el-radio>
            <el-radio label="Y">是</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="mcp服务ID数组" prop="mcpServers">
          <!-- 逗号分割 -->
          <el-input v-model="form.mcpServers" placeholder="请输入mcp服务ID数组" />
        </el-form-item>
        <el-form-item label="排序，越小越靠前" prop="sortOrder">
          <el-input v-model="form.sortOrder" placeholder="请输入排序，越小越靠前" />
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
  </div>
</template>

<script setup name="Prompt" lang="ts">
import { listPrompt, getPrompt, delPrompt, addPrompt, updatePrompt } from '@/api/client/prompt';
import { listModelAll } from '@/api/client/model';
import { listMcpServerAll } from '@/api/client/mcpserver';
import { ModelVO } from '@/api/client/model/types';
import { McpServerVO } from '@/api/client/mcpserver/types';
import { PromptVO, PromptQuery, PromptForm } from '@/api/client/prompt/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const modelList = ref<ModelVO[]>([]);
const mcpServerList = ref<McpServerVO[]>([]);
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
  status: undefined
};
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
    model: [{ required: true, message: '推荐模型ID不能为空', trigger: 'blur' }],
    temperature: [{ required: true, message: '推荐温度值不能为空', trigger: 'blur' }],
    topP: [{ required: true, message: 'topP参数不能为空', trigger: 'blur' }],
    frequencyPenalty: [{ required: true, message: '频率惩罚不能为空', trigger: 'blur' }],
    presencePenalty: [{ required: true, message: '存在惩罚不能为空', trigger: 'blur' }],
    searchMode: [{ required: true, message: '是否开启联网搜索不能为空', trigger: 'blur' }],
    mcpServers: [{ required: true, message: 'mcp服务ID数组不能为空', trigger: 'blur' }],
    sortOrder: [{ required: true, message: '排序，越小越靠前不能为空', trigger: 'blur' }],
    status: [{ required: true, message: '状态，N-正常，D-禁用不能为空', trigger: 'change' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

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
  dialog.visible = true;
  dialog.title = '修改提示词模版';
};

/** 提交按钮 */
const submitForm = () => {
  promptFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updatePrompt(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addPrompt(form.value).finally(() => (buttonLoading.value = false));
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

onMounted(() => {
  getList();
  listModelAll().then((res) => {
    modelList.value = res.data;
    console.log(modelList.value);
  });
  listMcpServerAll().then((res) => {
    mcpServerList.value = res.data;
    console.log(mcpServerList.value);
  });
});
</script>
