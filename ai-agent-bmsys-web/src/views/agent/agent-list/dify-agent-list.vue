<template>
  <div class="agent-list">
    <div class="filter-container">
      <div class="search-container">
        <el-input
          v-model="searchKeyword"
          placeholder="请输入智能体名称或描述进行搜索"
          prefix-icon="Search"
          clearable
          @input="handleSearch"
        ></el-input>
      </div>
      <div class="type-filter">
        <el-select v-model="selectedType" placeholder="按类型筛选" clearable @change="handleTypeChange">
          <el-option v-for="type in agentTypes" :key="type" :label="getTypeLabel(type)" :value="type"></el-option>
        </el-select>
      </div>
    </div>
    <el-row :gutter="20" class="agent-list-container">
      <el-col v-for="(item, index) in filteredAgentList" :key="index" :xs="24" :sm="12" :md="8" :lg="6">
        <el-card class="agent-card" shadow="hover" @click="handleAgentClick(item)">
          <div class="agent-card-content">
            <div class="agent-info">
              <h3 class="agent-title" :title="item.title">{{ item.title }}</h3>
              <div class="agent-type">
                <el-tag size="small" :type="getTagType(item.mode)">{{ item.mode }}</el-tag>
              </div>
              <p class="agent-description" :title="item.description">{{ item.description }}</p>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <el-empty v-if="filteredAgentList.length === 0 && !loading" :description="emptyDescription"></el-empty>
    <el-loading :loading="loading" text="Loading..."></el-loading>
  </div>
</template>

<script setup lang="ts" name="AgentList">
import { ref, onMounted, getCurrentInstance, ComponentInternalInstance, computed } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { getDifyUserAvailableAgents } from '@/api/system/agent/agent-user';
import { AgentVO } from '@/api/system/agent/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const router = useRouter();
const route = useRoute();
const loading = ref(false);

const agentList = ref<AgentVO[]>([]);

const searchKeyword = ref('');
const selectedType = ref('');
const originalAgentList = ref<AgentVO[]>([]);

// 可用的智能体类型列表
const agentTypes = computed(() => {
  // 从原始数据中提取所有不重复的类型
  const types = new Set(originalAgentList.value.map((item) => item.mode));
  return Array.from(types);
});

const getAgentList = async () => {
  loading.value = true;
  try {
    const { data } = await getDifyUserAvailableAgents();
    originalAgentList.value = data;
    agentList.value = data;
  } catch (error) {
    console.error('Error fetching agent list:', error);
  } finally {
    loading.value = false;
  }
};

// 获取类型的显示名称
const getTypeLabel = (type: string): string => {
  const typeLabels: Record<string, string> = {
    'chat': 'chat',
    'advanced-chat': 'advanced-chat',
    'agent-chat': 'agent-chat',
    'completion': 'completion',
    'workflow': 'workflow'
  };

  return typeLabels[type] || type;
};

// 根据搜索关键词和选择的类型过滤智能体列表
const filteredAgentList = computed(() => {
  let filtered = agentList.value;

  // 应用关键词或描述过滤
  if (searchKeyword.value) {
    filtered = filtered.filter((item) => {
      // 处理可能为 null 或 undefined 的情况
      if (!item.title) {
        item.title = '';
      }
      if (!item.description) {
        item.description = '';
      }
      // 将标题和描述转换为小写进行比较
      return (
        item.title.toLowerCase().includes(searchKeyword.value.toLowerCase()) ||
        item.description.toLowerCase().includes(searchKeyword.value.toLowerCase())
      );
    });
  }

  // 应用类型过滤
  if (selectedType.value) {
    filtered = filtered.filter((item) => item.mode && item.mode.toLowerCase() === selectedType.value.toLowerCase());
  }

  return filtered;
});

// 为空数据提供不同的描述
const emptyDescription = computed(() => {
  const conditions = [];

  if (searchKeyword.value) {
    conditions.push(`名称包含 "${searchKeyword.value}"`);
  }

  if (selectedType.value) {
    conditions.push(`类型为 "${getTypeLabel(selectedType.value)}"`);
  }

  if (conditions.length > 0) {
    return `未找到${conditions.join('且')}的智能体`;
  }

  return '暂无可用的智能体';
});

// 搜索处理函数
const handleSearch = () => {
  if (searchKeyword.value === '' && selectedType.value === '') {
    // 如果搜索框和类型选择都被清空，恢复显示所有智能体
    agentList.value = originalAgentList.value;
  }
};

// 类型选择处理函数
const handleTypeChange = () => {
  if (searchKeyword.value === '' && selectedType.value === '') {
    // 如果搜索框和类型选择都被清空，恢复显示所有智能体
    agentList.value = originalAgentList.value;
  }
};

onMounted(() => {
  getAgentList();
});

// 根据智能体模式返回对应的标签类型
const getTagType = (mode: string): '' | 'success' | 'warning' | 'info' | 'danger' => {
  const typeMap: Record<string, '' | 'success' | 'warning' | 'info' | 'danger'> = {
    'chat': 'success',
    'advanced-chat': 'success',
    'agent-chat': 'success',
    'completion': '',
    'workflow': 'warning',
    'default': ''
  };
  return typeMap[mode.toLowerCase()] || typeMap['default'];
};

const handleAgentClick = (item: AgentVO) => {
  // proxy?.$tab.openPage(`/agent-chat/${item.appCode}`, `${item.title}`);
  // 使用route，开启新页面
  // 构建完整的URL路径
  // 构建完整的URL路径
  const baseUrl = window.location.origin;

  // 确保路由基础路径处理正确
  let basePath = router.options.history.base || '';
  if (basePath && !basePath.endsWith('/')) {
    basePath += '/';
  }

  // 确保路径开头没有多余的斜杠
  const path = `agent-chat-new/${item.appCode}`.replace(/^\/+/, '');

  // 构建查询参数
  const queryParams = new URLSearchParams({ title: item.title }).toString();

  // 组合完整URL
  const fullUrl = `${baseUrl}/${basePath}${path}?${queryParams}`;

  // 将可能出现的双斜杠（不包括协议的双斜杠）替换为单斜杠
  const normalizedUrl = fullUrl.replace(/([^:]\/)\/+/g, '$1');

  // 在新标签页打开链接
  window.open(normalizedUrl, '_blank');
};
</script>

<style scoped lang="scss">
.agent-list {
  padding: 20px;

  &-container {
    margin-bottom: 20px;
  }

  .filter-container {
    display: flex;
    margin-bottom: 20px;
    gap: 20px;
    flex-wrap: wrap;
    align-items: center;

    .search-container {
      flex: 1;
      min-width: 200px;
      max-width: 500px;
    }

    .type-filter {
      width: 180px;
    }
  }

  .agent-card {
    height: 120px;
    margin-bottom: 20px;
    transition: transform 0.3s;
    cursor: pointer;

    &:hover {
      transform: translateY(-5px);
    }

    .agent-card-content {
      display: flex;
      flex-direction: column;
      height: 100%;
    }

    .agent-icon {
      margin-bottom: 15px;
      text-align: center;
    }

    .agent-info {
      flex: 1;
      display: flex;
      flex-direction: column;
    }

    .agent-title {
      margin: 0 0 8px;
      font-size: 16px;
      font-weight: 600;
      color: var(--el-text-color-primary);
      overflow: hidden;
      white-space: nowrap;
      text-overflow: ellipsis;
    }

    .agent-type {
      margin-bottom: 10px;
    }

    .agent-description {
      margin: 0;
      font-size: 14px;
      color: var(--el-text-color-secondary);
      overflow: hidden;
      text-overflow: ellipsis;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      line-height: 1.5;
      height: 3em;
    }
  }
}
</style>
