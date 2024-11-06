<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="用户ID" prop="userId">
              <el-input v-model="queryParams.userId" placeholder="请输入用户ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="queryParams.email" placeholder="请输入邮箱" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="所在地区" prop="areaCode">
              <el-select v-model="queryParams.areaCode" placeholder="请选择地区" filterable clearable>
                <el-option v-for="areaInfo in areaCNNameList" :key="areaInfo.areaCode" :label="areaInfo.areaCnName"
                  :value="areaInfo.areaCode" />
              </el-select>
            </el-form-item>
            <el-form-item label="用户状态" prop="userStatus">
              <el-select v-model="queryParams.userStatus" placeholder="请选择用户状态" clearable>
                <el-option v-for="dict in user_status" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
            <el-form-item label="注册时间" style="width: 308px">
              <el-date-picker v-model="dateRangeRegisterTime" value-format="YYYY-MM-DD HH:mm:ss" type="daterange"
                range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期"
                :default-time="[new Date(2000, 1, 1, 0, 0, 0), new Date(2000, 1, 1, 23, 59, 59)]" />
            </el-form-item>
            <el-form-item label="数据地区" prop="dzone">
              <el-select v-model="queryParams.dzone" placeholder="请选择数据地区" clearable>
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
          <!-- <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['user:info:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              v-hasPermi="['user:info:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              v-hasPermi="['user:info:remove']">删除</el-button>
          </el-col> -->
          <el-col :span="1.5">
            <el-popconfirm title="导出数据将会非常耗费资源，建议筛选数据区后导出，是否继续导出？" :hide-after="0" width="300px" @confirm="handleExport"
              icon="Warning">
              <template #reference>
                <el-button v-hasPermi="['user:info:export']" type="warning" plain icon="Download">导出</el-button>
              </template>
            </el-popconfirm>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="infoList" @selection-change="handleSelectionChange">
        <!-- <el-table-column type="selection" width="55" align="center" /> -->
        <el-table-column label="内部ID" align="center" prop="id" v-if="true" />
        <el-table-column label="用户ID" align="center" prop="userId" />
        <el-table-column label="邮箱" align="center" prop="email" />
        <el-table-column label="所在地区" align="center" prop="areaName" />
        <el-table-column label="用户状态" align="center" prop="userStatus">
          <template #default="scope">
            <dict-tag :options="user_status" :value="scope.row.userStatus" />
          </template>
        </el-table-column>
        <el-table-column label="注册时间" align="center" prop="registerTime" width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.registerTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="数据地区" align="center" prop="dzone">
          <template #default="scope">
            <dict-tag :options="zone_type" :value="scope.row.dzone" />
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
                v-hasPermi="['user:info:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="日志" placement="top">
              <el-button link type="primary" icon="Tickets" @click="handleToLog(scope.row)"
                v-hasPermi="['user:log:query']"></el-button>
            </el-tooltip>
            <el-tooltip content="注销" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
                v-hasPermi="['user:info:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改用户信息对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="infoFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户ID" prop="userId">
          <el-input :value="form.userId" placeholder="请输入邮箱" disabled />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" disabled />
        </el-form-item>
        <el-form-item label="用户状态" prop="userStatus">
          <el-select v-model="form.userStatus" placeholder="请选择用户状态">
            <el-option v-for="dict in user_status" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="数据地区" prop="dzone">
          <el-select v-model="form.dzone" placeholder="请选择数据地区" disabled>
            <el-option v-for="dict in zone_type" :key="dict.value" :label="dict.label" :value="dict.value"></el-option>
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

<script setup name="Info" lang="ts">
import { listInfo, getInfo, delInfo, addInfo, updateInfo } from '@/api/user/info';
import { InfoVO, InfoQuery, InfoForm } from '@/api/user/info/types';
import { listCNArea } from '@/api/global/area';
import { AreaVO } from '@/api/global/area/types';

// 中文地区名称列表，用于显示在表格里面
const areaCNNameList = ref<AreaVO[]>([])

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { zone_type, user_status } = toRefs<any>(proxy?.useDict('zone_type', 'user_status'));

const infoList = ref<InfoVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const dateRangeRegisterTime = ref<[DateModelType, DateModelType]>(['', '']);

const queryFormRef = ref<ElFormInstance>();
const infoFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: InfoForm = {
  userId: undefined,
  email: undefined,
  userStatus: undefined
}
const data = reactive<PageData<InfoForm, InfoQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    id: undefined,
    userId: undefined,
    email: undefined,
    areaCode: undefined,
    userStatus: undefined,
    dzone: undefined,
    params: {
      registerTime: undefined,
    }
  },
  rules: {
    userStatus: [
      { required: true, message: "用户状态不能为空", trigger: "change" }
    ]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询用户信息列表 */
const getList = async () => {
  loading.value = true;
  queryParams.value.params = {};
  proxy?.addDateRange(queryParams.value, dateRangeRegisterTime.value, 'RegisterTime');
  const res = await listInfo(queryParams.value);
  infoList.value = res.rows;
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
  infoFormRef.value?.resetFields();
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
const resetQuery = () => {
  dateRangeRegisterTime.value = ['', ''];
  queryFormRef.value?.resetFields();
  handleQuery();
}

/** 多选框选中数据 */
const handleSelectionChange = (selection: InfoVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加用户信息";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: InfoVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getInfo(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改用户信息";
}


/** 跳转到日志页面 */
const handleToLog = async (row?: InfoVO) => {
  const uid = row?.id || ids.value[0]
  const dzone = row?.dzone || undefined
  console.log('uid', uid);
  proxy?.$tab.openPage('/account/log', '用户日志', {
    uid,
    dzone
  });
}



/** 提交按钮 */
const submitForm = () => {
  infoFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateInfo(form.value).finally(() => buttonLoading.value = false);
      } else {
        await addInfo(form.value).finally(() => buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: InfoVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除(注销)用户信息编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delInfo(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('user/info/export', {
    ...queryParams.value
  }, `info_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getAreaCnNameList();
  getList();
});
</script>
