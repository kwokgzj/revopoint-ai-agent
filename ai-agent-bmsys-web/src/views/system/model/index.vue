<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="模型名称" prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入模型名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="模型显示名称" prop="displayName" :label-width="'auto'">
              <el-input v-model="queryParams.displayName" placeholder="请输入模型显示名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
<!--            <el-form-item label="模型图标URL地址" prop="icon">-->
<!--              <el-input v-model="queryParams.icon" placeholder="请输入模型图标URL地址" clearable @keyup.enter="handleQuery" />-->
<!--            </el-form-item>-->
<!--            <el-form-item label="模型功能描述" prop="description">-->
<!--              <el-input v-model="queryParams.description" placeholder="请输入模型功能描述" clearable @keyup.enter="handleQuery" />-->
<!--            </el-form-item>-->
<!--            <el-form-item label="上下文窗口大小" prop="contextSize">-->
<!--              <el-input v-model="queryParams.contextSize" placeholder="请输入上下文窗口大小" clearable @keyup.enter="handleQuery" />-->
<!--            </el-form-item>-->
<!--            <el-form-item label="模型类型: text/text2img/multimodal/embedding" prop="type">-->
<!--              <el-input v-model="queryParams.type" placeholder="请输入模型类型: text/text2img/multimodal/embedding" clearable @keyup.enter="handleQuery" />-->
<!--            </el-form-item>-->
<!--            <el-form-item label="创建时间" prop="createdAt">-->
<!--              <el-input v-model="queryParams.createdAt" placeholder="请输入创建时间" clearable @keyup.enter="handleQuery" />-->
<!--            </el-form-item>-->
<!--            <el-form-item label="更新时间" prop="updatedAt">-->
<!--              <el-input v-model="queryParams.updatedAt" placeholder="请输入更新时间" clearable @keyup.enter="handleQuery" />-->
<!--            </el-form-item>-->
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['system:model:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['system:model:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['system:model:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['system:model:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="modelList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="主键ID" align="center" prop="id" v-if="true" />
        <el-table-column label="模型名称" align="center" prop="name" />
        <el-table-column label="模型显示名称" align="center" prop="displayName" />
        <el-table-column label="模型图标URL地址" align="center" prop="icon" />
        <el-table-column label="模型功能描述" align="center" prop="description" />
        <el-table-column label="上下文窗口大小" align="center" prop="contextSize" />
        <el-table-column label="模型类型" align="center" prop="type" />
        <el-table-column label="模型能力" align="center" prop="abilities" />
        <el-table-column label="创建时间" align="center" prop="createdAt" />
        <el-table-column label="更新时间" align="center" prop="updatedAt" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['system:model:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['system:model:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改模型管理对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="modelFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="模型名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入模型名称" />
        </el-form-item>
        <el-form-item label="模型显示名称" prop="displayName">
          <el-input v-model="form.displayName" placeholder="请输入模型显示名称" />
        </el-form-item>
        <el-form-item label="模型图标URL地址" prop="icon">
          <el-input v-model="form.icon" placeholder="请输入模型图标URL地址" />
        </el-form-item>
        <el-form-item label="模型功能描述" prop="description">
          <el-input v-model="form.description" placeholder="请输入模型功能描述" />
        </el-form-item>
        <el-form-item label="上下文窗口大小" prop="contextSize">
          <el-input v-model="form.contextSize" placeholder="请输入上下文窗口大小" />
        </el-form-item>
        <el-form-item label="模型类型" prop="type">
          <el-input v-model="form.type" placeholder="请输入模型类型" />
        </el-form-item>
        <el-form-item label="模型类型" prop="type">
          <el-input v-model="form.abilities" placeholder="请输入模型能力，多个,隔开" />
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
import { listModel, getModel, delModel, addModel, updateModel } from '@/api/system/model';
import { ModelVO, ModelQuery, ModelForm } from '@/api/system/model/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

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
  createdAt: undefined,
  updatedAt: undefined
}
const data = reactive<PageData<ModelForm, ModelQuery>>({
  form: {...initFormData},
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
    params: {
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    name: [
      { required: true, message: "模型名称不能为空", trigger: "blur" }
    ],
    displayName: [
      { required: true, message: "模型显示名称不能为空", trigger: "blur" }
    ],
    icon: [
      { required: true, message: "模型图标URL地址不能为空", trigger: "blur" }
    ],
    description: [
      { required: true, message: "模型功能描述不能为空", trigger: "blur" }
    ],
    contextSize: [
      { required: true, message: "上下文窗口大小不能为空", trigger: "blur" }
    ],
    type: [
      { required: true, message: "模型类型不能为空", trigger: "blur" }
    ],
    abilities: [
      { required: true, message: "模型能力不能为空", trigger: "blur" }
    ]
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
}

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
}

/** 表单重置 */
const reset = () => {
  form.value = {...initFormData};
  modelFormRef.value?.resetFields();
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
}

/** 多选框选中数据 */
const handleSelectionChange = (selection: ModelVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加模型管理";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: ModelVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getModel(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改模型管理";
}

/** 提交按钮 */
const submitForm = () => {
  modelFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      // 如果 form.value 中有需要转换的字符串字段
      if (form.value.abilities&& typeof form.value.abilities === 'string') {
        form.value.abilityList = form.value.abilities.split(',').map(item => item.trim());
      }

      buttonLoading.value = true;
      if (form.value.id) {
        await updateModel(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addModel(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: ModelVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除模型管理编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delModel(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('api/models/export', {
    ...queryParams.value
  }, `model_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
