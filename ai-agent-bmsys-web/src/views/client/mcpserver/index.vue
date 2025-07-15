<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <!-- <el-form-item label="主键ID" prop="id">
              <el-input v-model="queryParams.id" placeholder="请输入主键ID" clearable @keyup.enter="handleQuery" />
            </el-form-item> -->
            <el-form-item label="服务ID" prop="name">
              <el-input v-model="queryParams.name" placeholder="请输入服务ID" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="服务名称" prop="displayName">
              <el-input v-model="queryParams.displayName" placeholder="请输入服务名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <!-- <el-form-item label="图标地址" prop="icon">
              <el-input v-model="queryParams.icon" placeholder="请输入图标地址" clearable @keyup.enter="handleQuery" />
            </el-form-item> -->
            <!-- <el-form-item label="简要描述" prop="description">
              <el-input v-model="queryParams.description" placeholder="请输入简要描述" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="详细描述" prop="longDescription">
              <el-input v-model="queryParams.longDescription" placeholder="请输入详细描述" clearable @keyup.enter="handleQuery" />
            </el-form-item> -->
            <el-form-item label="服务类型" prop="type">
              <el-select v-model="queryParams.type" placeholder="请选择服务类型" clearable>
                <!-- <el-option label="本地（stdio）" value="stdio" /> -->
                <el-option label="SSE" value="sse" />
                <el-option label="StreamableHttp" value="streamableHttp" />
                <el-option label="DXT离线包" value="dxt" />
              </el-select>
            </el-form-item>
            <!-- <el-form-item label="stdio命令" prop="command">
              <el-input v-model="queryParams.command" placeholder="请输入stdio命令" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="服务包名" prop="packageName">
              <el-input v-model="queryParams.packageName" placeholder="请输入服务包名" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="dxt包下载地址" prop="packageUrl">
              <el-input v-model="queryParams.packageUrl" placeholder="请输入dxt包下载地址" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="stdio命令参数" prop="commandArgs">
              <el-input v-model="queryParams.commandArgs" placeholder="请输入stdio命令参数" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="MCP服务地址" prop="baseUrl">
              <el-input v-model="queryParams.baseUrl" placeholder="请输入MCP服务地址" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="版本号" prop="version">
              <el-input v-model="queryParams.version" placeholder="请输入版本号" clearable @keyup.enter="handleQuery" />
            </el-form-item> -->
            <el-form-item label="平台系统" prop="platformOs">
              <el-select v-model="queryParams.platformOs" placeholder="请选择平台系统" clearable>
                <el-option label="通用（universal）" value="universal" />
                <el-option label="Windows" value="windows" />
                <el-option label="MacOS" value="darwin" />
                <el-option label="Linux" value="linux" />
              </el-select>
            </el-form-item>
            <el-form-item label="平台架构" prop="platformArch">
              <el-select v-model="queryParams.platformArch" placeholder="请选择平台架构" clearable>
                <el-option label="通用（universal）" value="universal" />
                <el-option label="x86_64" value="x86_64" />
                <el-option label="aarch64" value="aarch64" />
                <el-option label="i686" value="i686" />
              </el-select>
            </el-form-item>
            <el-form-item label="状态" prop="status">
              <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
                <el-option label="正常" value="N" />
                <el-option label="禁用" value="D" />
              </el-select>
            </el-form-item>
            <!-- <el-form-item label="创建时间" prop="createTime">
              <el-date-picker v-model="queryParams.createTime" clearable type="date" value-format="YYYY-MM-DD" placeholder="请选择创建时间" />
            </el-form-item>
            <el-form-item label="更新时间" prop="updateTime">
              <el-date-picker v-model="queryParams.updateTime" clearable type="date" value-format="YYYY-MM-DD" placeholder="请选择更新时间" />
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
            <el-button v-hasPermi="['client:mcpserver:add']" type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:mcpserver:edit']" type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()"
              >修改</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:mcpserver:remove']" type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()"
              >删除</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['client:mcpserver:export']" type="warning" plain icon="Download" @click="handleExport">导出</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button v-hasPermi="['agent:manage:grant']" type="info" plain icon="UserFilled" :disabled="multiple" @click="handleBatchAuth"
              >批量授权</el-button
            >
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @query-table="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" :data="mcpserverList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column v-if="false" label="主键ID" align="center" prop="id" width="120" />
        <el-table-column label="服务ID" align="center" prop="name" width="200" :show-overflow-tooltip="true">
          <template #default="scope">
            <el-link type="primary" :underline="false" @click="handleViewDetail(scope.row)">
              {{ scope.row.name }}
            </el-link>
          </template>
        </el-table-column>
        <el-table-column label="服务名称" align="center" prop="displayName" :show-overflow-tooltip="true" />
        <!-- <el-table-column label="图标" align="center" prop="icon" width="80">
          <template #default="scope">
            <el-image v-if="scope.row.icon" :src="scope.row.icon" style="width: 40px; height: 40px" fit="contain" />
            <span v-else>-</span>
          </template>
        </el-table-column> -->
        <el-table-column label="简要描述" align="center" prop="description" width="200" :show-overflow-tooltip="true" />
        <!-- <el-table-column label="详细描述" align="center" prop="longDescription" width="200" :show-overflow-tooltip="true" /> -->
        <el-table-column label="服务类型" align="center" prop="type" width="120">
          <template #default="scope">
            <el-tag v-if="scope.row.type === 'stdio'" type="success">本地</el-tag>
            <el-tag v-else-if="scope.row.type === 'sse'" type="info">SSE</el-tag>
            <el-tag v-else-if="scope.row.type === 'streamableHttp'" type="warning">StreamableHttp</el-tag>
            <el-tag v-else-if="scope.row.type === 'dxt'" type="danger">DXT离线包</el-tag>
            <el-tag v-else>{{ scope.row.type }}</el-tag>
          </template>
        </el-table-column>
        <!-- <el-table-column label="stdio命令" align="center" prop="command" width="100" :show-overflow-tooltip="true" />
        <el-table-column label="服务包名" align="center" prop="packageName" width="180" :show-overflow-tooltip="true" />
        <el-table-column label="dxt包下载地址" align="center" prop="packageUrl" width="200">
          <template #default="scope">
            <el-link v-if="scope.row.packageUrl" :href="scope.row.packageUrl" :underline="false" target="_blank" type="primary">
              {{ scope.row.packageUrl }}
            </el-link>
            <span v-else>-</span>
          </template>
        </el-table-column> -->
        <!-- <el-table-column label="stdio命令参数" align="center" prop="commandArgs" width="150" :show-overflow-tooltip="true" />
        <el-table-column label="MCP服务地址" align="center" prop="baseUrl" width="200">
          <template #default="scope">
            <el-link v-if="scope.row.baseUrl" :href="scope.row.baseUrl" :underline="false" target="_blank" type="primary">
              {{ scope.row.baseUrl }}
            </el-link>
            <span v-else>-</span>
          </template>
        </el-table-column> -->
        <el-table-column label="版本号" align="center" prop="version" width="100" />
        <el-table-column label="平台系统" align="center" prop="platformOs" width="100">
          <template #default="scope">
            <el-tag v-if="scope.row.platformOs === 'universal'" type="success">通用</el-tag>
            <el-tag v-else-if="scope.row.platformOs === 'windows'" type="info">Windows</el-tag>
            <el-tag v-else-if="scope.row.platformOs === 'darwin'" type="warning">MacOS</el-tag>
            <el-tag v-else-if="scope.row.platformOs === 'linux'" type="danger">Linux</el-tag>
            <el-tag v-else>{{ scope.row.platformOs }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="平台架构" align="center" prop="platformArch" width="100">
          <template #default="scope">
            <el-tag v-if="scope.row.platformArch === 'universal'" type="success">通用</el-tag>
            <el-tag v-else-if="scope.row.platformArch === 'x86_64'" type="info">x86_64</el-tag>
            <el-tag v-else-if="scope.row.platformArch === 'aarch64'" type="warning">aarch64</el-tag>
            <el-tag v-else-if="scope.row.platformArch === 'i686'" type="danger">i686</el-tag>
            <el-tag v-else>{{ scope.row.platformArch }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" prop="status" width="80">
          <template #default="scope">
            <el-tag v-if="scope.row.status === 'N'" type="success">正常</el-tag>
            <el-tag v-else-if="scope.row.status === 'D'" type="danger">禁用</el-tag>
            <el-tag v-else>{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" align="center" prop="createTime" />
        <el-table-column label="更新时间" align="center" prop="updateTime" />
        <el-table-column label="操作" align="center" width="180" class-name="small-padding fixed-width" fixed="right">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button v-hasPermi="['client:mcpserver:edit']" link type="primary" icon="Edit" @click="handleUpdate(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="授权" placement="top">
              <el-button v-hasPermi="['agent:manage:grant']" link type="success" icon="UserFilled" @click="handleAuth(scope.row)"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button v-hasPermi="['client:mcpserver:remove']" link type="primary" icon="Delete" @click="handleDelete(scope.row)"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" :total="total" @pagination="getList" />
    </el-card>
    <!-- 添加或修改MCP Server对话框 -->
    <el-dialog v-model="dialog.visible" :title="dialog.title" width="500px" append-to-body>
      <el-form ref="mcpserverFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="服务ID" prop="name">
          <el-input v-model="form.name" placeholder="请输入服务ID" />
        </el-form-item>
        <el-form-item label="服务名称" prop="displayName">
          <el-input v-model="form.displayName" placeholder="请输入服务名称" />
        </el-form-item>
        <el-form-item label="图标" prop="icon">
          <el-input v-model="form.icon" placeholder="请输入图标" />
        </el-form-item>
        <el-form-item label="短描述" prop="description">
          <el-input v-model="form.description" placeholder="请输入短描述" />
        </el-form-item>
        <el-form-item label="长描述" prop="longDescription">
          <el-input v-model="form.longDescription" type="textarea" placeholder="请输入长描述" />
        </el-form-item>
        <el-form-item label="服务类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择服务类型">
            <!-- <el-option label="本地（stdio）" value="stdio" /> -->
            <el-option label="SSE" value="sse" />
            <el-option label="StreamableHttp" value="streamableHttp" />
            <el-option label="DXT离线包" value="dxt" />
          </el-select>
        </el-form-item>
        <!-- stdio专属字段 -->
        <el-form-item v-if="form.type === 'stdio'" label="命令" prop="command">
          <el-input v-model="form.command" placeholder="请输入命令" />
          <div class="form-tip">stdio专属命令：npx、uvx</div>
        </el-form-item>
        <el-form-item v-if="form.type === 'stdio'" label="包名" prop="packageName">
          <el-input v-model="form.packageName" placeholder="请输入包名" />
        </el-form-item>
        <el-form-item v-if="form.type === 'stdio'" label="命令参数" prop="commandArgs">
          <el-input v-model="form.commandArgs" placeholder="请输入命令参数" />
        </el-form-item>
        <!-- dxt专属包下载地址 -->
        <el-form-item v-if="form.type === 'dxt'" label="包下载地址" prop="packageUrl">
          <el-input v-model="form.packageUrl" placeholder="请输入dxt包下载地址" />
          <div class="form-tip">dxt专属包下载地址</div>
        </el-form-item>
        <!-- sse/streamableHttp专属基础URL -->
        <el-form-item v-if="form.type === 'sse' || form.type === 'streamableHttp'" label="基础URL" prop="baseUrl">
          <el-input v-model="form.baseUrl" placeholder="请输入基础URL" />
          <div class="form-tip">sse/streamableHttp专属基础URL</div>
        </el-form-item>
        <el-form-item label="版本" prop="version">
          <el-input v-model="form.version" placeholder="请输入版本" />
        </el-form-item>
        <el-form-item label="平台系统" prop="platformOs">
          <el-select v-model="form.platformOs" placeholder="请选择平台系统">
            <el-option label="通用（universal）" value="universal" />
            <el-option label="Windows" value="windows" />
            <el-option label="MacOS" value="darwin" />
            <el-option label="Linux" value="linux" />
          </el-select>
        </el-form-item>
        <el-form-item label="平台架构" prop="platformArch">
          <el-select v-model="form.platformArch" placeholder="请选择平台架构">
            <el-option label="通用（universal）" value="universal" />
            <el-option label="x86_64" value="x86_64" />
            <el-option label="aarch64" value="aarch64" />
            <el-option label="i686" value="i686" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态">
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

    <!-- 详情对话框 -->
    <el-dialog v-model="detailDialog.visible" :title="detailDialog.title" width="800px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="服务ID">
          {{ detailData.name || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="服务名称">
          {{ detailData.displayName || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="图标">
          {{ detailData.icon || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="短描述">
          {{ detailData.description || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="长描述" :span="2">
          <div class="whitespace-pre-wrap">{{ detailData.longDescription || '-' }}</div>
        </el-descriptions-item>
        <el-descriptions-item label="服务类型">
          {{ detailData.type || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="命令">
          {{ detailData.command || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="包名">
          {{ detailData.packageName || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="包URL">
          {{ detailData.packageUrl || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="命令参数">
          {{ detailData.commandArgs || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="基础URL">
          {{ detailData.baseUrl || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="版本">
          {{ detailData.version || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="平台系统">
          {{ detailData.platformOs || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="平台架构">
          {{ detailData.platformArch || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag v-if="detailData.status === 'N'" type="success">正常</el-tag>
          <el-tag v-else-if="detailData.status === 'D'" type="danger">禁用</el-tag>
          <el-tag v-else>{{ detailData.status || '-' }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="创建时间">
          {{ parseTime(detailData.createTime, '{y}-{m}-{d} {h}:{i}:{s}') || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="更新时间">
          {{ parseTime(detailData.updateTime, '{y}-{m}-{d} {h}:{i}:{s}') || '-' }}
        </el-descriptions-item>
      </el-descriptions>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="detailDialog.visible = false">关 闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Mcpserver" lang="ts">
import {
  listMcpServer,
  getMcpServer,
  delMcpServer,
  addMcpServer,
  updateMcpServer,
  queryMcpDepartmentPrivileges,
  queryMcpPersonalPrivileges,
  updateMcpAuthorization,
  batchAuthMcpServer
} from '@/api/client/mcpserver';
import { McpServerVO, McpServerQuery, McpServerForm, BatchAuthMcpForm } from '@/api/client/mcpserver/types';
import { DeptVO } from '@/api/system/dept/types';
import { UserVO } from '@/api/system/user/types';
import api from '@/api/system/user';
import { getCurrentInstance, ComponentInternalInstance, ref, reactive, toRefs, onMounted } from 'vue';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const mcpserverList = ref<McpServerVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const mcpserverFormRef = ref<ElFormInstance>();
const batchAuthFormRef = ref<ElFormInstance>();
const authFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const detailDialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const batchAuthDialog = reactive<DialogOption>({
  visible: false,
  title: '批量授权'
});

const authDialog = reactive<DialogOption>({
  visible: false,
  title: '单个授权'
});

const detailData = ref<McpServerVO>({} as McpServerVO);

const batchAuthForm = reactive<BatchAuthMcpForm>({
  agentIds: [],
  departmentPrivileges: [],
  personalPrivileges: []
});

const authForm = reactive({
  appCode: '',
  appTitle: '',
  departmentPrivileges: [] as number[],
  personalPrivileges: [] as number[]
});

// 部门和用户选项
const deptOptions = ref<DeptVO[]>([]);
const userOptions = ref<UserVO[]>([]);

const initFormData: McpserverForm = {
  id: undefined,
  name: undefined,
  displayName: undefined,
  icon: undefined,
  description: undefined,
  longDescription: undefined,
  type: undefined,
  command: undefined,
  packageName: undefined,
  packageUrl: undefined,
  commandArgs: undefined,
  baseUrl: undefined,
  version: undefined,
  platformOs: undefined,
  platformArch: undefined,
  status: undefined,
  createTime: undefined,
  updateTime: undefined
};
const data = reactive<PageData<McpserverForm, McpserverQuery>>({
  form: { ...initFormData },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    id: undefined,
    name: undefined,
    displayName: undefined,
    icon: undefined,
    description: undefined,
    longDescription: undefined,
    type: undefined,
    command: undefined,
    packageName: undefined,
    packageUrl: undefined,
    commandArgs: undefined,
    baseUrl: undefined,
    version: undefined,
    platformOs: undefined,
    platformArch: undefined,
    status: undefined,
    createTime: undefined,
    updateTime: undefined,
    params: {}
  },
  rules: {
    id: [{ required: true, message: '主键ID不能为空', trigger: 'blur' }],
    name: [{ required: true, message: '服务ID不能为空', trigger: 'blur' }],
    displayName: [{ required: true, message: '服务名称不能为空', trigger: 'blur' }],
    description: [{ required: true, message: '短服务描述不能为空', trigger: 'blur' }],
    type: [{ required: true, message: '服务类型不能为空', trigger: 'blur' }],
    // command: [{ required: true, message: 'stdio专属命令：npx、uvx不能为空', trigger: 'blur' }],
    platformOs: [{ required: true, message: '平台系统不能为空', trigger: 'blur' }],
    platformArch: [{ required: true, message: '平台架构不能为空', trigger: 'blur' }],
    status: [{ required: true, message: '状态不能为空', trigger: 'blur' }],
    createTime: [{ required: true, message: '创建时间不能为空', trigger: 'blur' }],
    updateTime: [{ required: true, message: '更新时间不能为空', trigger: 'blur' }]
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询MCP Server列表 */
const getList = async () => {
  loading.value = true;
  const res = await listMcpServer(queryParams.value);
  mcpserverList.value = res.rows;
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
  mcpserverFormRef.value?.resetFields();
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
const handleSelectionChange = (selection: McpserverVO[]) => {
  ids.value = selection.map((item) => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
};

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = '添加MCP Server';
};

/** 修改按钮操作 */
const handleUpdate = async (row?: McpserverVO) => {
  reset();
  const _id = row?.id || ids.value[0];
  const res = await getMcpServer(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = '修改MCP Server';
};

/** 提交按钮 */
const submitForm = () => {
  mcpserverFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateMcpServer(form.value).finally(() => (buttonLoading.value = false));
      } else {
        await addMcpServer(form.value).finally(() => (buttonLoading.value = false));
      }
      proxy?.$modal.msgSuccess('操作成功');
      dialog.visible = false;
      await getList();
    }
  });
};

/** 删除按钮操作 */
const handleDelete = async (row?: McpserverVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除MCP Server编号为"' + _ids + '"的数据项？').finally(() => (loading.value = false));
  await delMcpServer(_ids);
  proxy?.$modal.msgSuccess('删除成功');
  await getList();
};

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download(
    'client/mcpserver/export',
    {
      ...queryParams.value
    },
    `mcpserver_${new Date().getTime()}.xlsx`
  );
};

/** 查看详情按钮操作 */
const handleViewDetail = (row: McpserverVO) => {
  detailData.value = { ...row };
  detailDialog.visible = true;
  detailDialog.title = `MCP Server详情 - ${row.name}`;
};

/** 批量授权按钮操作 */
const handleBatchAuth = async () => {
  if (ids.value.length === 0) {
    proxy?.$modal.msgError('请选择要授权的MCP Server');
    return;
  }

  // 获取部门和用户数据
  await loadDeptAndUserOptions();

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
  try {
    buttonLoading.value = true;
    await batchAuthMcpServer(batchAuthForm);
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
const handleAuth = async (row: McpserverVO) => {
  // 获取部门和用户数据
  await loadDeptAndUserOptions();

  authForm.appCode = row.id.toString();
  authForm.appTitle = row.displayName;

  // 查询当前应用的权限信息
  try {
    const [deptRes, userRes] = await Promise.all([queryMcpDepartmentPrivileges(row.id), queryMcpPersonalPrivileges(row.id)]);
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
  try {
    buttonLoading.value = true;
    await updateMcpAuthorization(authForm.appCode, authForm.departmentPrivileges, authForm.personalPrivileges);
    proxy?.$modal.msgSuccess('授权成功');
    authDialog.visible = false;
    await getList();
  } catch (error) {
    console.error('授权失败:', error);
  } finally {
    buttonLoading.value = false;
  }
};

/** 加载部门和用户选项 */
const loadDeptAndUserOptions = async () => {
  try {
    // 加载部门数据
    const deptRes = await api.deptTreeSelect();
    deptOptions.value = deptRes.data || [];

    // 加载用户数据
    const userRes = await api.listUserBrief();
    userOptions.value = userRes.data || [];
  } catch (error) {
    console.error('加载部门和用户选项失败:', error);
  }
};

/** 过滤部门树结构的下拉框数据 */
const handleDepartmentFilter = (value: string, option: any) => {
  if (value) {
    return option.props.label.toLowerCase().indexOf(value.toLowerCase()) !== -1;
  } else {
    return true;
  }
};

/** 过滤用户下拉框数据 */
const handleUserFilter = (value: string, option: any) => {
  return option.props.label.toLowerCase().indexOf(value.toLowerCase()) !== -1;
};

onMounted(() => {
  getList();
});
</script>

<style scoped>
.form-tip {
  font-size: 12px;
  color: #909399;
  margin-top: 4px;
  line-height: 1.4;
}

.flex {
  display: flex;
}

.items-center {
  align-items: center;
}

.whitespace-pre-wrap {
  white-space: pre-wrap;
}
</style>
