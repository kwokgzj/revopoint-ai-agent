<template>
  <div class="agent-chat">
    <!-- 内嵌一个全屏ifreame，显示聊天内容 -->
    <iframe
      :src="iframeUrl"
      style="width: 100%; height: 100vh; border: none; position: absolute; top: 0; left: 0"
      allowfullscreen
      sandbox="allow-same-origin allow-scripts allow-forms allow-popups allow-modals allow-downloads allow-presentation"
    ></iframe>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';

const iframeUrl = ref('http://dify.i.ai.chishine3d.com:5080/chat/zY1Kd2yURjO8OG7B'); // 替换为实际的聊天页面URL

// 从路由中获取传递的参数
const route = useRoute();
const params = route.query; // 获取路由参数
console.log('params', params); // 打印参数
// 打印路由path传参信息,路由定义：agent-chat/:appid
const appid = route.params.appid; // 获取路由参数appid
console.log('appid', appid); // 打印参数appid
</script>
