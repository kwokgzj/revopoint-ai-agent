<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <!-- 下拉框选择地区列表 -->
            <el-form-item label="地区" prop="areaCode">
              <el-select v-model="queryParams.areaCode" placeholder="请选择地区" clearable filterable>
                <el-option v-for="areaInfo in areaCNNameList" :key="areaInfo.areaCode" :label="areaInfo.areaCnName"
                  :value="areaInfo.areaCode" />
              </el-select>
            </el-form-item>
            <el-form-item label="域名" prop="domain">
              <el-input v-model="queryParams.domain" placeholder="请输入域名" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="服务区" prop="dzone">
              <el-select v-model="queryParams.dzone" placeholder="请选择数据源所在地" clearable>
                <el-option v-for="dict in zone_type" :key="dict.value" :label="dict.label" :value="dict.value" />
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd"
              v-hasPermi="['global:domain:add']">新增</el-button>
          </el-col>
          <!-- <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['global:domain:edit']">修改</el-button>
          </el-col> -->
          <!-- <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['global:domain:remove']">删除</el-button>
          </el-col> -->
          <!-- <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['global:domain:export']">导出</el-button>
          </el-col> -->
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="domainList" @selection-change="handleSelectionChange">
        <!-- <el-table-column type="selection" width="55" align="center" /> -->
        <el-table-column label="地区码" align="center" prop="areaCode" v-if="true" width="120" />
        <el-table-column label="地区名" align="center" width="200">
          <template #default="scope">
            <span>{{ getAreaCnName(scope.row.areaCode) }}</span>
          </template>
        </el-table-column>

        <el-table-column label="数据源所在地" align="center" prop="dzone" width="200">
          <template #default="scope">
            <dict-tag :options="zone_type" :value="scope.row.dzone" />
          </template>
        </el-table-column>
        <el-table-column label="域名" align="center" prop="domain" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="120">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
                v-hasPermi="['global:domain:edit']"></el-button>
            </el-tooltip>
            <!-- <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
                v-hasPermi="['global:domain:remove']"></el-button>
            </el-tooltip> -->
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改地区域名对应对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="domainFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="地区" prop="areaCode">
          <el-select v-model="form.areaCode" placeholder="请选择地区" filterable :disabled="dialog.title.includes('修改')">
            <el-option v-for="areaInfo in areaCNNameList" :key="areaInfo.areaCode" :label="areaInfo.areaCnName"
              :value="areaInfo.areaCode" />
          </el-select>
        </el-form-item>

        <el-form-item label="服务区" prop="dzone">
          <el-select v-model="form.dzone" placeholder="请选择服务区">
            <el-option v-for="dict in zone_type" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <!-- <el-form-item label="域名" prop="domain">
          <el-input v-model="form.domain" placeholder="根据服务区自动填充" disabled />
        </el-form-item> -->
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

<script setup name="Domain" lang="ts">
import { listDomain, getDomain, delDomain, addDomain, updateDomain } from '@/api/global/domain';
import { DomainVO, DomainQuery, DomainForm } from '@/api/global/domain/types';
import { listCNArea } from '@/api/global/area';
import { AreaVO } from '@/api/global/area/types';
import { log } from 'console';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { zone_type } = toRefs<any>(proxy?.useDict('zone_type'));

const domainList = ref<DomainVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

// 中文地区名称列表，用于显示在表格里面
const areaCNNameList = ref<AreaVO[]>([])

const queryFormRef = ref<ElFormInstance>();
const domainFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: DomainForm = {
  areaCode: undefined,
  // domain: undefined,
  dzone: undefined
}
const data = reactive<PageData<DomainForm, DomainQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    domain: undefined,
    dzone: undefined,
    areaCode: undefined,
    params: {
    }
  },
  rules: {
    areaCode: [
      { required: true, message: "地区码不能为空", trigger: "blur" }
    ],
    dzone: [
      { required: true, message: "数据源所在地不能为空", trigger: "change" }
    ]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询地区域名对应列表 */
const getList = async () => {
  loading.value = true;
  const res = await listDomain(queryParams.value);
  domainList.value = res.rows;
  total.value = res.total;
  loading.value = false;
}

/** 加载中文地区名称列表 */
const getAreaCnNameList = async () => {
  loading.value = true;
  const res = await listCNArea()
  areaCNNameList.value = res.data
  // console.log('areaCNNameList', areaCNNameList.value);
}

/** 通过地区代码获取中文名称 */
const getAreaCnName = (areaCode: string) => {
  if ('DEFAULT' == areaCode) {
    return '默认'
  }
  const area = areaCNNameList.value.find(item => item.areaCode === areaCode)
  return area ? area?.areaCnName : '/'
}


/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
}

/** 表单重置 */
const reset = () => {
  form.value = { ...initFormData };
  domainFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: DomainVO[]) => {
  ids.value = selection.map(item => item.areaCode);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加地区域名对应";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: DomainVO) => {
  reset();
  const _areaCode = row?.areaCode || ids.value[0]
  const res = await getDomain(_areaCode);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改地区域名对应";
}

/** 提交按钮 */
const submitForm = () => {
  domainFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.areaCode) {
        await updateDomain(form.value).finally(() => buttonLoading.value = false);
      } else {
        await addDomain(form.value).finally(() => buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: DomainVO) => {
  const _areaCodes = row?.areaCode || ids.value;
  await proxy?.$modal.confirm('是否确认删除地区域名对应编号为"' + _areaCodes + '"的数据项？').finally(() => loading.value = false);
  await delDomain(_areaCodes);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('global/domain/export', {
    ...queryParams.value
  }, `domain_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getAreaCnNameList();
  getList();
});
</script>
