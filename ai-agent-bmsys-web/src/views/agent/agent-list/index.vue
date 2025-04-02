<template>
  <div class="agent-list">
    <el-row :gutter="20" class="agent-list-container">
      <el-col v-for="(item, index) in agentList" :key="index" :xs="24" :sm="12" :md="8" :lg="6">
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
    <el-empty v-if="agentList.length === 0 && !loading" description="暂无可用的智能体"></el-empty>
    <el-loading :loading="loading" text="Loading..."></el-loading>
  </div>
</template>

<script setup lang="ts" name="AgentList">
import { ref, onMounted, getCurrentInstance, ComponentInternalInstance } from 'vue';
import { useRouter } from 'vue-router';
import { getUserAvailableAgents } from '@/api/system/agent/agent-user';
import { AgentVO } from '@/api/system/agent/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const router = useRouter();
const loading = ref(false);

const agentList = ref<AgentVO[]>([]);

const getAgentList = async () => {
  loading.value = true;
  try {
    const { data } = await getUserAvailableAgents();
    agentList.value = data;
  } catch (error) {
    console.error('Error fetching agent list:', error);
  } finally {
    loading.value = false;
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
  // 改为使用智能体的实际ID而非随机数
  proxy?.$tab.openPage(`/agent-chat/${item.appCode}`, `${item.title}`);
};
</script>

<style scoped lang="scss">
.agent-list {
  padding: 20px;

  &-container {
    margin-bottom: 20px;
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
