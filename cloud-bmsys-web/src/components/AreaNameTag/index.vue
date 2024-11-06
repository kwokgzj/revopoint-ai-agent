<template>
    <span>{{ areaCnName }}</span>
</template>


<script lang="ts" setup name="AreaName">
interface Props {
    areaCode: string
}

import { useAreaStore } from '@/store/modules/area'

const props = withDefaults(defineProps<Props>(), {
    areaCode: ''
});

const areaCnName = computed(() => {
    return useAreaStore().getAreaCnName(props.areaCode)
})

onMounted(() => {
    useAreaStore().loadAreaCnNameList()
})

</script>