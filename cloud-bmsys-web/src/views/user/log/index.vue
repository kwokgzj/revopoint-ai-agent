<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter"
      :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="用户ID" prop="uid">
              <el-input v-model="queryParams.uid" placeholder="请输入用户ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="类型" prop="actType">
              <el-select v-model="queryParams.actType" placeholder="请选择类型" clearable>
                <el-option v-for="dict in userlog_active_type" :key="dict.value" :label="dict.label"
                  :value="dict.value" />
              </el-select>
            </el-form-item>
            <el-form-item label="描述" prop="actDesc">
              <el-input v-model="queryParams.actDesc" placeholder="请输入描述" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="操作IP" prop="ip">
              <el-input v-model="queryParams.ip" placeholder="请输入操作IP" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="操作地区" prop="ipArea">
              <el-input v-model="queryParams.ipArea" placeholder="请输入地区" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="OS版本" prop="osVersion">
              <el-input v-model="queryParams.osVersion" placeholder="请输入OS版本" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="软件" prop="software">
              <el-input v-model="queryParams.software" placeholder="请输入软件" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="软件版本" prop="softwareVersion">
              <el-input v-model="queryParams.softwareVersion" placeholder="请输入软件版本" clearable
                @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="操作时间" style="width: 308px">
              <el-date-picker v-model="dateRangeCreateTime" value-format="YYYY-MM-DD HH:mm:ss" type="datetimerange"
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
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['user:log:add']">新增</el-button>
          </el-col> -->
          <!-- <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              v-hasPermi="['user:log:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              v-hasPermi="['user:log:remove']">删除</el-button>
          </el-col> -->
          <el-col :span="1.5">
            <el-popconfirm title="导出数据将会非常耗费资源，建议筛选数据区后导出，是否继续导出？" :hide-after="0" width="300px" @confirm="handleExport"
              icon="Warning">
              <template #reference>
                <el-button v-hasPermi="['user:log:export']" type="warning" plain icon="Download">导出</el-button>
              </template>
            </el-popconfirm>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="logList" @selection-change="handleSelectionChange" border>
        <!-- <el-table-column type="selection" width="55" align="center" /> -->
        <el-table-column label="主键ID" align="center" prop="id" v-if="false" />
        <el-table-column label="用户ID" align="center" prop="uid" width="180" resizable />
        <el-table-column label="类型" align="center" prop="actType" show-overflow-tooltip width="80">
          <template #default="scope">
            <dict-tag :options="userlog_active_type" :value="scope.row.actType" />
          </template>
        </el-table-column>
        <el-table-column label="操作IP" align="center" prop="ip" show-overflow-tooltip width="120" resizable />
        <el-table-column label="地区" align="center" prop="ipArea" width="120" show-overflow-tooltip />
        <el-table-column label="描述" align="center" prop="actDesc" show-overflow-tooltip resizable min-width="80" />
        <el-table-column label="OS" align="center" prop="osType" width="80" show-overflow-tooltip />
        <el-table-column label="OS版本" align="center" prop="osVersion" width="80" show-overflow-tooltip />
        <el-table-column label="软件" align="center" prop="software" resizable show-overflow-tooltip width="80" />
        <el-table-column label="软件版本" align="center" prop="softwareVersion" show-overflow-tooltip width="80"
          resizable />
        <el-table-column label="操作时间" align="center" prop="createTime" show-overflow-tooltip width="180">
          <template #default="scope">
            <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
          </template>
        </el-table-column>

        <el-table-column label="数据区" align="center" prop="dzone" width="60">
          <template #default="scope">
            <dict-tag :options="zone_type" :value="scope.row.dzone" />
          </template>
        </el-table-column>
        <!-- <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
                v-hasPermi="['user:log:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
                v-hasPermi="['user:log:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column> -->
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改用户日志对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="logFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用户ID" prop="uid">
          <el-input v-model="form.uid" placeholder="请输入用户ID" />
        </el-form-item>
        <el-form-item label="类型" prop="actType">
          <el-select v-model="form.actType" placeholder="请选择类型">
            <el-option v-for="dict in userlog_active_type" :key="dict.value" :label="dict.label"
              :value="dict.value"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="描述" prop="actDesc">
          <el-input v-model="form.actDesc" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="操作IP" prop="ip">
          <el-input v-model="form.ip" placeholder="请输入操作IP" />
        </el-form-item>
        <el-form-item label="地区" prop="ipArea">
          <el-input v-model="form.ipArea" placeholder="请输入地区" />
        </el-form-item>
        <el-form-item label="OS版本" prop="osVersion">
          <el-input v-model="form.osVersion" placeholder="请输入OS版本" />
        </el-form-item>
        <el-form-item label="软件" prop="software">
          <el-input v-model="form.software" placeholder="请输入软件" />
        </el-form-item>
        <el-form-item label="软件版本" prop="softwareVersion">
          <el-input v-model="form.softwareVersion" placeholder="请输入软件版本" />
        </el-form-item>
        <el-form-item label="操作时间" prop="createTime">
          <el-date-picker clearable v-model="form.createTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss"
            placeholder="请选择操作时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="数据地区" prop="dzone">
          <el-select v-model="form.dzone" placeholder="请选择数据地区">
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

<script setup name="Log" lang="ts">
import { listLog, getLog, delLog, addLog, updateLog } from '@/api/user/log';
import { LogVO, LogQuery, LogForm } from '@/api/user/log/types';
import { fa } from 'element-plus/es/locale/index.mjs';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const { zone_type, userlog_active_type } = toRefs<any>(proxy?.useDict('zone_type', 'userlog_active_type'));

const logList = ref<LogVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const dateRangeCreateTime = ref<[DateModelType, DateModelType]>(['', '']);

const queryFormRef = ref<ElFormInstance>();
const logFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: LogForm = {
  id: undefined,
  uid: undefined,
  actType: undefined,
  actDesc: undefined,
  ip: undefined,
  ipArea: undefined,
  osType: undefined,
  osVersion: undefined,
  software: undefined,
  softwareVersion: undefined,
  createTime: undefined,
  dzone: undefined
}
const data = reactive<PageData<LogForm, LogQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    uid: undefined,
    actType: undefined,
    actDesc: undefined,
    ip: undefined,
    ipArea: undefined,
    osType: undefined,
    osVersion: undefined,
    software: undefined,
    softwareVersion: undefined,
    dzone: undefined,
    params: {
      createTime: undefined,
    }
  },
  rules: {
    id: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    uid: [
      { required: true, message: "用户ID不能为空", trigger: "blur" }
    ],
    actType: [
      { required: true, message: "类型不能为空", trigger: "change" }
    ],
    actDesc: [
      { required: true, message: "描述不能为空", trigger: "blur" }
    ],
    ip: [
      { required: true, message: "操作IP不能为空", trigger: "blur" }
    ],
    ipArea: [
      { required: true, message: "地区不能为空", trigger: "blur" }
    ],
    osType: [
      { required: true, message: "OS不能为空", trigger: "change" }
    ],
    osVersion: [
      { required: true, message: "OS版本不能为空", trigger: "blur" }
    ],
    software: [
      { required: true, message: "软件不能为空", trigger: "blur" }
    ],
    softwareVersion: [
      { required: true, message: "软件版本不能为空", trigger: "blur" }
    ],
    dzone: [
      { required: true, message: "数据地区不能为空", trigger: "change" }
    ]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询用户日志列表 */
const getList = async () => {
  loading.value = true;
  queryParams.value.params = {};
  proxy?.addDateRange(queryParams.value, dateRangeCreateTime.value, 'CreateTime');
  const res = await listLog(queryParams.value);
  logList.value = res.rows;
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
  logFormRef.value?.resetFields();
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
const resetQuery = () => {
  dateRangeCreateTime.value = ['', ''];
  queryFormRef.value?.resetFields();
  handleQuery();
}

/** 多选框选中数据 */
const handleSelectionChange = (selection: LogVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加用户日志";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: LogVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getLog(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改用户日志";
}

/** 提交按钮 */
const submitForm = () => {
  logFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateLog(form.value).finally(() => buttonLoading.value = false);
      } else {
        await addLog(form.value).finally(() => buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: LogVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除用户日志编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delLog(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('user/log/export', {
    ...queryParams.value
  }, `log_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  if (proxy?.$route.query.uid) {
    queryParams.value.uid = proxy?.$route.query.uid as string;
  }
  if (proxy?.$route.query.dzone) {
    queryParams.value.dzone = proxy?.$route.query.dzone as string;
  }
  getList();
});
</script>
