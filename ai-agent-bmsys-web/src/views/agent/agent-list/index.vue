<template>
  <div class="agent-list">
    <div class="agent-list-header">
      <h2>Agent List</h2>
    </div>
    <div>
      <button @click="testClick()">Go to Agent Chat</button>
    </div>
  </div>
</template>

<script setup lang="ts" name="AgentList">
import { tr } from 'element-plus/es/locale/index.mjs';
import { getCurrentInstance, ComponentInternalInstance } from 'vue';
import { useRouter } from 'vue-router';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;
const router = useRouter();
const testClick = () => {
  // Navigate to the agent chat page
  const random = Math.floor(Math.random() * 1000);
  console.log('random', random);
  proxy?.$tab.openPage('/agent-chat/' + random, '智能体-' + random);
};
</script>
