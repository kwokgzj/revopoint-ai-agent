<template>
    <el-dialog :model-value="visible" @update:model-value="$emit('update:visible', $event)" :title="title" width="500px"
        append-to-body>
        <el-form ref="authFormRef" :model="authForm" label-width="80px">
            <el-form-item :label="`${entityName}名称`">
                <el-input v-model="authForm.appTitle" disabled />
            </el-form-item>
            <el-form-item label="部门权限" prop="departmentPrivileges">
                <el-tree-select v-model="authForm.departmentPrivileges" multiple :data="deptOptions"
                    :props="{ value: 'id', label: 'label', children: 'children' }" value-key="id" placeholder="请选择归属部门"
                    check-strictly filterable @filter-method="handleDepartmentFilter" />
            </el-form-item>
            <el-form-item label="个人权限" prop="personalPrivileges">
                <el-select v-model="authForm.personalPrivileges" filterable multiple placeholder="请选择用户"
                    @filter-method="handleUserFilter">
                    <el-option v-for="item in userOptions" :key="item.userId"
                        :label="`${item.nickName}（${item.userName}）`" :value="item.userId" />
                </el-select>
            </el-form-item>
        </el-form>
        <template #footer>
            <div class="dialog-footer">
                <el-button :loading="buttonLoading" type="primary" @click="handleSubmit">确 定</el-button>
                <el-button @click="handleCancel">取 消</el-button>
            </div>
        </template>
    </el-dialog>
</template>

<script setup lang="ts">
import type { AuthFormData } from './types';
import type { DeptVO } from '@/api/system/dept/types';
import type { UserVO } from '@/api/system/user/types';

interface Props {
    visible: boolean;
    title: string;
    entityName: string;
    authForm: AuthFormData;
    deptOptions: DeptVO[];
    userOptions: UserVO[];
    buttonLoading: boolean;
}

interface Emits {
    (e: 'update:visible', value: boolean): void;
    (e: 'submit'): void;
    (e: 'cancel'): void;
    (e: 'user-filter', value: string, option: any): boolean;
    (e: 'department-filter', value: string, option: any): boolean;
}

const props = defineProps<Props>();
const emit = defineEmits<Emits>();

// 简化写法，直接在模板中使用$emit

const handleSubmit = () => {
    emit('submit');
};

const handleCancel = () => {
    emit('cancel');
};

const handleUserFilter = (value: string, option: any) => {
    return emit('user-filter', value, option);
};

const handleDepartmentFilter = (value: string, option: any) => {
    return emit('department-filter', value, option);
};
</script>
