<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="地区码" prop="areaCode">
              <el-input v-model="queryParams.areaCode" placeholder="请输入地区码" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="外文名称" prop="areaName">
              <el-input v-model="queryParams.areaName" placeholder="请输入名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="中文名称" prop="areaCnName">
              <el-input v-model="queryParams.areaCnName" placeholder="请输入中文名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="语言" prop="locale">
              <el-input v-model="queryParams.locale" placeholder="请输入语言" clearable @keyup.enter="handleQuery" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd"
              v-hasPermi="['global:area:add']">新增</el-button>
          </el-col>
          <!-- <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['global:area:edit']">修改</el-button>
          </el-col> -->
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              v-hasPermi="['global:area:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport"
              v-hasPermi="['global:area:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="areaList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <!-- <el-table-column label="ID" align="center" prop="id" v-if="true" /> -->
        <el-table-column label="地区码" align="center" prop="areaCode" width="80" />
        <el-table-column label="外文名称" align="center" prop="areaName" />
        <el-table-column label="中文名称" align="center" prop="areaCnName" />
        <el-table-column label="排序" align="center" prop="sort" width="120" />
        <el-table-column label="语言" align="center" prop="locale" width="120" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="120">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
                v-hasPermi="['global:area:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
                v-hasPermi="['global:area:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改地区名称对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="areaFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="地区码" prop="areaCode">
          <el-input v-model="form.areaCode" placeholder="请输入地区码" :disabled="dialog.title.includes('修改')" />
        </el-form-item>
        <el-form-item label="外文名称" prop="areaName">
          <el-input v-model="form.areaName" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="中文名称" prop="areaCnName">
          <el-input v-model="form.areaCnName" placeholder="请输入中文名称" :disabled="dialog.title.includes('修改')" />
        </el-form-item>
        <el-form-item label="排序" prop="sort">
          <el-input v-model="form.sort" placeholder="请输入排序" />
        </el-form-item>
        <el-form-item label="语言" prop="locale">
          <el-input v-model="form.locale" placeholder="请输入语言" :disabled="dialog.title.includes('修改')" />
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

<script setup name="Area" lang="ts">
import { listArea, getArea, delArea, addArea, updateArea } from '@/api/global/area';
import { AreaVO, AreaQuery, AreaForm } from '@/api/global/area/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const areaList = ref<AreaVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const areaFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: AreaForm = {
  areaCode: undefined,
  areaName: undefined,
  areaCnName: undefined,
  sort: undefined,
  locale: undefined
}
const data = reactive<PageData<AreaForm, AreaQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    areaCode: undefined,
    areaName: undefined,
    areaCnName: undefined,
    sort: undefined,
    locale: undefined,
    params: {
    }
  },
  rules: {
    areaCode: [
      { required: true, message: "地区码不能为空", trigger: "blur" }
    ],
    areaName: [
      { required: true, message: "名称不能为空", trigger: "blur" }
    ],
    areaCnName: [
      { required: true, message: "中文名称不能为空", trigger: "blur" }
    ],
    sort: [
      { required: true, message: "排序不能为空", trigger: "blur" }
    ],
    locale: [
      { required: true, message: "语言不能为空", trigger: "blur" }
    ]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询地区名称列表 */
const getList = async () => {
  loading.value = true;
  const res = await listArea(queryParams.value);
  areaList.value = res.rows;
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
  form.value = { ...initFormData };
  areaFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: AreaVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加地区名称";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: AreaVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getArea(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改地区名称";
}

/** 提交按钮 */
const submitForm = () => {
  areaFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateArea(form.value).finally(() => buttonLoading.value = false);
      } else {
        await addArea(form.value).finally(() => buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: AreaVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除地区名称编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delArea(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('global/area/export', {
    ...queryParams.value
  }, `area_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
