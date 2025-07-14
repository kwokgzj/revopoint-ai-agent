import vue from '@vitejs/plugin-vue';
import createUnoCss from './unocss';
import createAutoImport from './auto-import';
import createComponents from './components';
import createIcons from './icons';
import createSvgIconsPlugin from './svg-icon';
import createCompression from './compression';
import createSetupExtend from './setup-extend';
import createI18n from './i18n';
import path from 'path';
import Inspector from 'vite-plugin-vue-inspector';
import vueDevTools from 'vite-plugin-vue-devtools';

export default (viteEnv: any, isBuild = false): [] => {
  const vitePlugins: any = [];
  vitePlugins.push(vue());
  vitePlugins.push(createUnoCss());
  vitePlugins.push(createAutoImport(path));
  vitePlugins.push(createComponents(path));
  vitePlugins.push(createCompression(viteEnv));
  vitePlugins.push(createIcons());
  vitePlugins.push(createSvgIconsPlugin(path, isBuild));
  vitePlugins.push(createSetupExtend());
  vitePlugins.push(createI18n(path));
  vitePlugins.push(vueDevTools({
    launchEditor: 'cursor',
  }));
  // vitePlugins.push(
  //   Inspector({
  //     // 可选配置
  //     // enabled: true // 默认在开发环境中启用
  //     toggleButtonVisibility: 'always' // 显示切换按钮
  //   })
  // );
  return vitePlugins;
};
