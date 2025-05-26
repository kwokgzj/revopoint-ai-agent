<template>
  <div class="agent-chat">
    <!-- 加载中动画 -->
    <div v-if="loading" class="loading-container">
      <el-skeleton :rows="10" animated />
      <el-skeleton style="margin-top: 20px" :rows="5" animated />
    </div>

    <!-- 错误提示 -->
    <el-alert
      v-if="error"
      :title="error.message || '加载失败'"
      type="error"
      description="无法加载聊天界面，请检查网络连接或联系管理员"
      show-icon
      center
      :closable="false"
      class="error-alert"
    >
      <template #default>
        <div class="error-content">
          <p class="error-description">无法加载聊天界面，请检查网络连接或联系管理员</p>
          <el-button type="primary" @click="retryLoading">重试</el-button>
        </div>
      </template>
    </el-alert>

    <!-- 内嵌一个iframe，显示聊天内容，不使用position:absolute，适配布局 -->
    <iframe
      v-show="iframeUrl && !loading && !error"
      :src="iframeUrl"
      class="chat-iframe"
      allowfullscreen
      sandbox="allow-same-origin allow-scripts allow-forms allow-popups allow-modals allow-downloads allow-presentation"
    ></iframe>
  </div>
</template>

<script setup lang="ts" name="AgentChat">
import { onMounted, ref, onBeforeMount } from 'vue';
import { useRoute } from 'vue-router';
import { ElMessage } from 'element-plus';
import { getDifyChatUrlAndSecret } from '@/api/system/agent/agent-user';

const iframeUrl = ref(null);
const loading = ref(true);
const error = ref(null);
const iframeLoading = ref(true); // 新增iframe加载状态
const route = useRoute();

// 加载聊天URL和密钥
const loadChatUrl = async () => {
  console.log('iframeUrl.value', iframeUrl.value);
  if (iframeUrl.value) {
    // 如果iframeUrl已经存在，直接返回，不再请求
    return;
  }
  loading.value = true;
  iframeLoading.value = true;
  error.value = null;

  try {
    // 打印路由path传参信息,路由定义：agent-chat/:appcode
    const appcode = route.params.appcode;
    console.log('appcode', appcode);

    // 调用API获取聊天页面的URL和密钥
    const appcodeStr = Array.isArray(appcode) ? appcode[0] : appcode;
    const { data } = await getDifyChatUrlAndSecret(appcodeStr);
    console.log('data', data);

    if (!data) {
      throw new Error('获取聊天URL失败，服务器返回空数据');
    }

    iframeUrl.value = data;
    // 成功消息移到iframe加载完成后显示
    ElMessage({
      type: 'success',
      message: '秘钥获取成功，正在加载聊天界面',
      duration: 3000
    });

    // 修改页面标题为route传参的title
    const pageTitle = route.query.title;
    const pageTitleStr = Array.isArray(pageTitle) ? pageTitle[0] : pageTitle;
    document.title = (pageTitleStr ? decodeURIComponent(pageTitleStr) : '聊天界面') + ' - Revopoint智能体管理系统';
  } catch (err) {
    console.error('Error fetching chat URL:', err);
    error.value = err;
    ElMessage({
      type: 'error',
      message: '聊天界面加载失败',
      duration: 3000
    });
    iframeLoading.value = false;
  } finally {
    loading.value = false;
  }
};

// 重试加载
const retryLoading = () => {
  loadChatUrl();
};

onMounted(() => {
  loadChatUrl();
});
</script>
<style scoped>
.agent-chat {
  width: 100%;
  height: 100%;
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: #f5f7fa;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.loading-container {
  padding: 40px;
  max-width: 800px;
  margin: 0 auto;
}

.error-alert {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 80%;
  max-width: 500px;
}

.error-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-top: 16px;
}

.error-description {
  margin-bottom: 16px;
  color: #606266;
}

.chat-iframe {
  flex: 1;
  width: 100%;
  height: calc(100% - 20px); /* 减去可能的边距 */
  min-height: 500px; /* 确保最小高度 */
  border: none;
  background-color: #ffffff;
}
</style>
