<template>
  <div class="p-2">
    <el-card shadow="never">
      <template #header>
        <div class="flex justify-between items-center">
          <span class="text-lg font-medium">{{ pageTitle }}</span>
          <el-button icon="Back" @click="handleBack">返回</el-button>
        </div>
      </template>

      <el-form ref="promptFormRef" :model="form" :rules="rules" label-width="120px" class="max-w-4xl">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入提示词标题" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="N">正常</el-radio>
                <el-radio label="D">禁用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入描述" />
        </el-form-item>

        <el-form-item label="系统提示词内容" prop="systemPrompt">
          <el-input v-model="form.systemPrompt" type="textarea" :rows="12"
            placeholder="请输入提示词内容，支持变量替换，如：{{user_input}}" show-word-limit maxlength="10000"
            class="system-prompt-textarea" />
        </el-form-item>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="推荐模型" prop="model">
              <el-select v-model="form.model" placeholder="请选择推荐模型" clearable style="width: 100%">
                <el-option v-for="model in modelList" :key="model.name" :label="model.displayName"
                  :value="model.name" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联网搜索" prop="searchMode">
              <el-radio-group v-model="form.searchMode">
                <el-radio label="Y">开启</el-radio>
                <el-radio label="N">不开启</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 模型参数设置 -->
        <el-divider content-position="left">模型参数设置</el-divider>

        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="温度值" prop="temperature">
              <el-input-number v-model="form.temperature" :min="0" :max="2" :step="0.1" :precision="1"
                placeholder="0.0-2.0" style="width: 100%" />
              <div class="text-xs text-gray-500 mt-1">控制输出的随机性，值越高越随机</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="Top P" prop="topP">
              <el-input-number v-model="form.topP" :min="0" :max="1" :step="0.1" :precision="1" placeholder="0.0-1.0"
                style="width: 100%" />
              <div class="text-xs text-gray-500 mt-1">核采样参数，控制词汇选择范围</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="排序" prop="sortOrder">
              <el-input-number v-model="form.sortOrder" :min="0" :max="9999" placeholder="数字越小越靠前"
                style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="频率惩罚" prop="frequencyPenalty">
              <el-input-number v-model="form.frequencyPenalty" :min="0" :max="2" :step="0.1" :precision="1"
                placeholder="0.0-2.0" style="width: 100%" />
              <div class="text-xs text-gray-500 mt-1">降低重复词汇出现的频率</div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="存在惩罚" prop="presencePenalty">
              <el-input-number v-model="form.presencePenalty" :min="0" :max="2" :step="0.1" :precision="1"
                placeholder="0.0-2.0" style="width: 100%" />
              <div class="text-xs text-gray-500 mt-1">鼓励模型谈论新话题</div>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="MCP服务" prop="mcpServers">
          <el-select v-model="mcpServerArray" placeholder="请选择需要开启MCP服务" multiple clearable style="width: 100%">
            <el-option v-for="server in mcpServerList" :key="server.name" :label="server.displayName"
              :value="server.name" />
          </el-select>
          <div class="text-xs text-gray-500 mt-1">用户使用时，只会开启具备相应权限的MCP Server</div>
        </el-form-item>

        <el-form-item label="标签" prop="tags">
          <el-select v-model="form.tags" placeholder="请选择标签" multiple clearable style="width: 100%">
            <el-option v-for="tag in prompttagList" :key="tag.id" :label="tag.tagName" :value="tag.id" />
          </el-select>
        </el-form-item>

        <el-form-item>
          <el-button :loading="buttonLoading" type="primary" size="large" @click="submitForm">
            {{ form.id ? '更新' : '创建' }}
          </el-button>
          <el-button size="large" @click="handleBack">取消</el-button>
          <el-button v-if="form.id" type="info" size="large" @click="handlePreview">预览</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup name="PromptEdit" lang="ts">
import { ref, reactive, computed, onMounted, getCurrentInstance, ComponentInternalInstance } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { FormInstance } from 'element-plus';
import {
  getPrompt,
  addPrompt,
  updatePrompt
} from '@/api/client/prompt';
import { listModelAll } from '@/api/client/model';
import { listMcpServerAll } from '@/api/client/mcpserver';
import { listAllPrompttag } from '@/api/client/prompttag';
import { ModelVO } from '@/api/client/model/types';
import { McpServerVO } from '@/api/client/mcpserver/types';
import { PromptForm } from '@/api/client/prompt/types';
import { PrompttagVO } from '@/api/client/prompttag/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const route = useRoute();
const router = useRouter();

const modelList = ref<ModelVO[]>([]);
const mcpServerList = ref<McpServerVO[]>([]);
const prompttagList = ref<PrompttagVO[]>([]);

const buttonLoading = ref(false);
const promptFormRef = ref<FormInstance>();
const mcpServerArray = ref<string[]>([]);

const pageTitle = computed(() => {
  return form.value.id ? '编辑提示词' : '新增提示词';
});

const initFormData: PromptForm = {
  id: undefined,
  title: undefined,
  description: undefined,
  systemPrompt: undefined,
  model: undefined,
  temperature: 0.7,
  topP: 0.9,
  frequencyPenalty: 0.0,
  presencePenalty: 0.0,
  searchMode: 'N' as any,
  mcpServers: undefined,
  sortOrder: 100,
  status: 'N',
  tags: []
};

const form = ref<PromptForm>({ ...initFormData });

const rules = reactive({
  title: [{ required: true, message: '提示词标题不能为空', trigger: 'blur' }],
  description: [{ required: true, message: '描述不能为空', trigger: 'blur' }],
  systemPrompt: [{ required: true, message: '提示词内容不能为空', trigger: 'blur' }],
  searchMode: [{ required: true, message: '是否开启联网搜索不能为空', trigger: 'blur' }],
  sortOrder: [{ required: true, message: '排序不能为空', trigger: 'blur' }],
  status: [{ required: true, message: '状态不能为空', trigger: 'change' }],
  temperature: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (value !== undefined && value !== null && (value < 0 || value > 2)) {
          callback(new Error('温度值必须在0-2之间'));
        } else {
          callback();
        }
      },
      trigger: 'blur'
    }
  ],
  topP: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (value !== undefined && value !== null && (value < 0 || value > 1)) {
          callback(new Error('Top P值必须在0-1之间'));
        } else {
          callback();
        }
      },
      trigger: 'blur'
    }
  ],
  frequencyPenalty: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (value !== undefined && value !== null && (value < 0 || value > 2)) {
          callback(new Error('频率惩罚值必须在0-2之间'));
        } else {
          callback();
        }
      },
      trigger: 'blur'
    }
  ],
  presencePenalty: [
    {
      validator: (rule: any, value: any, callback: any) => {
        if (value !== undefined && value !== null && (value < 0 || value > 2)) {
          callback(new Error('存在惩罚值必须在0-2之间'));
        } else {
          callback();
        }
      },
      trigger: 'blur'
    }
  ]
});

/** 返回列表页 */
const handleBack = () => {
  proxy?.$tab.closePage();
};

/** 预览提示词 */
const handlePreview = () => {
  proxy?.$modal.msgWarning('预览功能开发中...');
};

/** 初始化数据 */
const initData = async () => {
  // 加载下拉选项数据
  await Promise.all([
    listModelAll().then((res) => {
      modelList.value = res.data;
    }),
    listMcpServerAll().then((res) => {
      mcpServerList.value = res.data;
    }),
    listAllPrompttag().then((res) => {
      prompttagList.value = res.data;
    })
  ]);

  // 如果有ID参数，加载编辑数据
  const id = route.params.id as string;
  if (id && id !== 'add') {
    try {
      const res = await getPrompt(id);
      Object.assign(form.value, res.data);

      // 将MCP服务字符串转换为数组
      if (res.data.mcpServers) {
        mcpServerArray.value = res.data.mcpServers.split(',').filter((item) => item.trim());
      } else {
        mcpServerArray.value = [];
      }

      // 处理标签数据转换
      if (res.data.tags) {
        if (typeof res.data.tags === 'string') {
          form.value.tags = res.data.tags
            .split(',')
            .filter((item) => item.trim())
            .map((item) => item.trim());
        } else if (Array.isArray(res.data.tags)) {
          form.value.tags = res.data.tags.map((item) => item.id);
        }
      } else {
        form.value.tags = [];
      }
    } catch (error) {
      console.error('加载提示词数据失败:', error);
      proxy?.$modal.msgError('加载数据失败');
      handleBack();
    }
  }
};

/** 提交表单 */
const submitForm = () => {
  promptFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;

      try {
        // 将MCP服务数组转换为字符串
        const submitData = { ...form.value };
        submitData.mcpServers = mcpServerArray.value.join(',');

        if (form.value.id) {
          await updatePrompt(submitData);
          proxy?.$modal.msgSuccess('更新成功');
        } else {
          await addPrompt(submitData);
          proxy?.$modal.msgSuccess('创建成功');
        }

        handleBack();
      } catch (error) {
        console.error('提交失败:', error);
        proxy?.$modal.msgError('提交失败');
      } finally {
        buttonLoading.value = false;
      }
    }
  });
};

onMounted(() => {
  initData();
});
</script>

<style scoped>
.system-prompt-textarea :deep(.el-textarea__inner) {
  font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
  font-size: 14px;
  line-height: 1.5;
}

.max-w-4xl {
  max-width: 56rem;
}
</style>
