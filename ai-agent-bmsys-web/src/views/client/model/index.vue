<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="模型标识" prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入模型标识" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="模型显示名称" prop="displayName" :label-width="'auto'">
              <el-input v-model="queryParams.displayName" placeholder="请输入模型显示名称" clearable @keyup.enter="handleQuery" />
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
            <el-button v-hasPermi="['system:model:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:model:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['system:model:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="modelList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="true" label="主键ID" align="center" prop="id" />
        <el-table-column label="模型标识" align="center" prop="name" />
        <el-table-column label="显示名称" align="center" prop="displayName" />
        <el-table-column label="模型图标" align="center" prop="icon">
          <template #default="scope">
            <el-image :src="scope.row.icon" style="width: 30px; height: 30px" fit="contain" />
          </template>
        </el-table-column>
        <el-table-column label="模型功能描述" :show-overflow-tooltip="true" align="center" prop="description" />
        <el-table-column label="上下文窗口大小" align="center" prop="contextSize" />

        <!-- 类型，使用el-tag展示 -->
        <el-table-column label="模型类型" align="center" prop="type">
          <template #default="scope">
            <el-tag v-if="getTypeObj(scope.row.type)" size="small">
              {{ getTypeObj(scope.row.type).label }}
            </el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>

        <!-- 能力，使用el-tag展示，可以多个 -->
        <el-table-column label="模型能力" align="center" prop="abilities">
          <template #default="scope">
            <template v-if="getAbilityObjs(scope.row.abilities).length">
              <el-tag v-for="item in getAbilityObjs(scope.row.abilities)" :key="item.value" size="small" class="mr-1" disable-transitions>
                {{ item.label }}
              </el-tag>
            </template>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="排序" align="center" prop="sortOrder" />
        <el-table-column label="状态" align="center" prop="status">
          <!-- N-正常，D-禁用-->
          <template #default="scope">
            <el-tag v-if="scope.row.status === 'N'" size="small" type="success">正常</el-tag>
            <el-tag v-else-if="scope.row.status === 'D'" size="small" type="warning">禁用</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" align="center" prop="createdAt" />
        <el-table-column label="更新时间" align="center" prop="updatedAt" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['system:model:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['system:model:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>

    <!-- 添加或修改模型管理对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="modelFormRef" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="模型标识" prop="name">
          <el-input v-model="form.name" placeholder="请输入模型标识" />
        </el-form-item>
        <el-form-item label="显示名称" prop="displayName">
          <el-input v-model="form.displayName" placeholder="请输入模型显示名称" />
        </el-form-item>
        <el-form-item label="图标URL" prop="icon">
          <el-input v-model="form.icon" placeholder="请输入模型图标URL地址" />
        </el-form-item>
        <el-form-item label="模型功能描述" prop="description">
          <el-input v-model="form.description" placeholder="请输入模型功能描述" />
        </el-form-item>
        <el-form-item label="上下文窗口" prop="contextSize">
          <el-input v-model="form.contextSize" placeholder="请输入上下文窗口大小" />
        </el-form-item>

        <!-- 类型下拉使用统一数组 -->
        <el-form-item label="模型类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择模型类型">
            <el-option v-for="item in modelTypeList" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>

        <!-- 能力下拉多选使用统一数组 -->
        <el-form-item label="模型能力" prop="abilityList">
          <el-select v-model="form.abilityList" placeholder="请选择模型能力" multiple>
            <el-option v-for="item in modelAbilityList" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>

        <!-- 排序-->
        <el-form-item label="排序" prop="sortOrder">
          <el-input v-model="form.sortOrder" placeholder="请输入排序" />
        </el-form-item>

        <!-- 状态 -->
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态">
            <!-- N-正常，D-禁用 -->
            <el-option label="正常" value="N" />
            <el-option label="禁用" value="D" />
          </el-select>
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

<script setup name="Model" lang="ts">
import { listModel, getModel, delModel, addModel, updateModel } from '@/api/client/model';
import { ModelVO, ModelQuery, ModelForm } from '@/api/client/model/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

/* ===================== 模型类型和能力数组 枚举定义 ===================== */
/**
 * 模型类型列表
 * tagType 用于 el-tag 样式，可根据实际需求定制
 */
const modelTypeList = [
  { label: '聊天模型', value: 'chat', tagType: 'primary' },
  { label: '嵌入模型', value: 'embeddings', tagType: 'success' },
  { label: '文转语音输出', value: 'speech', tagType: 'warning' },
  { label: '重排序', value: 'reranker', tagType: 'info' }
];

/**
 * 模型能力列表
 * tagType 用于 el-tag 样式，可根据实际需求定制
 */
const modelAbilityList = [
  { label: '方法调用', value: 'functionCall', tagType: 'primary' },
  { label: '推理', value: 'reasoning', tagType: 'success' },
  { label: '视觉', value: 'vision', tagType: 'warning' }
];

/**
 * 根据类型value取对应类型对象
 */
const getTypeObj = (v: string) => modelTypeList.find((item) => item.value === v);

/**
 * 能力支持字符串如 'functionCall,reasoning' 或数组，返回能力对象数组
 */
const getAbilityObjs = (v: string | string[] | undefined) => {
  if (!v) return [];
  // 如果已经是数组，直接用，否则分割字符串
  let arr = Array.isArray(v) ? v : v.split(',').filter(Boolean);
  // 保证都为有效能力
  return arr.map((val) => modelAbilityList.find((item) => item.value === val)).filter(Boolean) as typeof modelAbilityList;
};
/* ===================== END ===================== */

/* 其余业务逻辑和原文件一致，略微调整注释 */

const modelList = ref<ModelVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const modelFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: ModelForm = {
  id: undefined,
  name: undefined,
  displayName: undefined,
  icon: undefined,
  description: undefined,
  contextSize: undefined,
  type: undefined,
  abilities: undefined,
  abilityList: [],
  status: undefined,
  sortOrder: undefined,
  createdAt: undefined,
  updatedAt: undefined
};
const data = reactive<PageData<ModelForm, ModelQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: undefined,
    displayName: undefined,
    icon: undefined,
    description: undefined,
    contextSize: undefined,
    type: undefined,
    abilities: undefined,
    abilityList: [],
    createdAt: undefined,
    updatedAt: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键ID不能为空', trigger: 'blur' }],
    name: [{ required: true, message: '模型标识不能为空', trigger: 'blur' }],
    displayName: [{ required: true, message: '模型显示名称不能为空', trigger: 'blur' }],
    icon: [{ required: true, message: '模型图标URL地址不能为空', trigger: 'blur' }],
    description: [{ required: true, message: '模型功能描述不能为空', trigger: 'blur' }],
    contextSize: [{ required: true, message: '上下文窗口大小不能为空', trigger: 'blur' }],
    type: [{ required: true, message: '模型类型不能为空', trigger: 'blur' }]
    // abilityList: [{ required: true, message: '模型能力不能为空', trigger: 'change' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询模型管理列表 */
const getList = async () => {
  loading.value = true;
  const res = await listModel(queryParams.value);
  modelList.value = res.rows;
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
  modelFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: ModelVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加模型';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: ModelVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getModel(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改模型';
};

/** 提交按钮 */
const submitForm = () => {
  modelFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateModel(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addModel(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: ModelVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除模型管理编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delModel(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'api/models/export',
    {
      ...queryParams.value
    },
    `model_${new Date().getTime()}.xlsx`
  );
};

onMounted(() => {
  getList();
});
</script>
