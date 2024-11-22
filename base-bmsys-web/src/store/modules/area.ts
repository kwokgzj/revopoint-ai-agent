// 国家/地区 缓存
import { listCNArea } from '@/api/global/area';
import { AreaVO } from '@/api/global/area/types';

export const useAreaStore = defineStore('area', () => {
  // 中文地区名称列表，用于显示在表格里面
  const areaCNNameList = ref<AreaVO[]>([]);

  /** 加载中文地区名称列表 */
  const loadAreaCnNameList = async () => {
    if (areaCNNameList.value.length > 0) {
      return;
    }
    const res = await listCNArea();
    areaCNNameList.value = res.data;
    // console.log('areaCNNameList', areaCNNameList.value);
  };

  /** 通过地区代码获取中文名称 */
  const getAreaCnName = computed(() => (areaCode: string) => {
    if ('DEFAULT' == areaCode) {
      return '默认';
    }
    const area = areaCNNameList.value.find((item) => item.areaCode === areaCode);
    return area ? area?.areaCnName : '/';
  });

  return {
    areaCNNameList,
    getAreaCnName,
    loadAreaCnNameList
  };
});

export default useAreaStore;
