import { ref, reactive } from 'vue';
import type { AuthConfig, AuthFormData, BatchAuthFormData } from './types';
import { DeptVO } from '@/api/system/dept/types';
import { UserVO } from '@/api/system/user/types';
import api from '@/api/system/user';

export function useAuthorization(config: AuthConfig) {
    // 部门和用户选项
    const deptOptions = ref<DeptVO[]>([]);
    const userOptions = ref<UserVO[]>([]);

    // 批量授权相关
    const batchAuthDialog = reactive({
        visible: false,
        title: `批量授权${config.entityName}`
    });

    const batchAuthForm = reactive<BatchAuthFormData>({
        agentIds: [],
        departmentPrivileges: [],
        personalPrivileges: []
    });

    // 单个授权相关
    const authDialog = reactive({
        visible: false,
        title: `${config.entityName}授权`
    });

    const authForm = reactive<AuthFormData>({
        appCode: '',
        appTitle: '',
        departmentPrivileges: [],
        personalPrivileges: []
    });

    // 加载状态
    const buttonLoading = ref(false);

    /** 查询部门下拉树结构 */
    const getDeptTreeSelect = async () => {
        const res = await api.deptTreeSelect();
        deptOptions.value = res.data;
    };

    /** 查询用户列表 */
    const getUserListSelect = async () => {
        const res = await api.listUserBrief();
        userOptions.value = res.data;
    };

    /** 过滤用户下拉框数据 */
    const handleUserFilter = (value: string, option: any) => {
        return option.props.label.toLowerCase().indexOf(value.toLowerCase()) !== -1;
    };

    /** 过滤部门树结构的下拉框数据 */
    const handleDepartmentFilter = (value: string, option: any) => {
        if (value) {
            return option.props.label.toLowerCase().indexOf(value.toLowerCase()) !== -1;
        } else {
            return true;
        }
    };

    /** 批量授权按钮操作 */
    const handleBatchAuth = (selectedIds: Array<string | number>, entityName?: string) => {
        if (selectedIds.length === 0) {
            // 这里需要从外部传入消息提示方法
            console.error(`请选择需要授权的${entityName || config.entityName}`);
            return;
        }
        batchAuthForm.agentIds = [...selectedIds];
        batchAuthForm.departmentPrivileges = [];
        batchAuthForm.personalPrivileges = [];
        batchAuthDialog.visible = true;
    };

    /** 取消批量授权 */
    const cancelBatchAuth = () => {
        batchAuthDialog.visible = false;
        batchAuthForm.agentIds = [];
        batchAuthForm.departmentPrivileges = [];
        batchAuthForm.personalPrivileges = [];
    };

    /** 提交批量授权 */
    const submitBatchAuth = async (onSuccess?: () => void) => {
        buttonLoading.value = true;
        try {
            await config.batchAuth(batchAuthForm);
            // 这里需要从外部传入成功消息提示
            console.log('批量授权成功');
            batchAuthDialog.visible = false;
            onSuccess?.();
        } catch (error) {
            console.error('批量授权失败:', error);
        } finally {
            buttonLoading.value = false;
        }
    };

    /** 单个授权按钮操作 */
    const handleAuth = async (appCode: string, appTitle: string) => {
        authForm.appCode = appCode;
        authForm.appTitle = appTitle;

        // 查询当前应用的权限信息
        try {
            const [deptRes, userRes] = await Promise.all([
                config.queryDeptPrivileges(appCode),
                config.queryUserPrivileges(appCode)
            ]);
            authForm.departmentPrivileges = deptRes.data || [];
            authForm.personalPrivileges = userRes.data || [];
        } catch (error) {
            console.error('查询权限信息失败:', error);
            authForm.departmentPrivileges = [];
            authForm.personalPrivileges = [];
        }

        authDialog.visible = true;
    };

    /** 取消单个授权 */
    const cancelAuth = () => {
        authDialog.visible = false;
        authForm.appCode = '';
        authForm.appTitle = '';
        authForm.departmentPrivileges = [];
        authForm.personalPrivileges = [];
    };

    /** 提交单个授权 */
    const submitAuth = async (onSuccess?: () => void) => {
        buttonLoading.value = true;
        try {
            await config.updateAuth(authForm.appCode, authForm.departmentPrivileges, authForm.personalPrivileges);
            // 这里需要从外部传入成功消息提示
            console.log('授权成功');
            authDialog.visible = false;
            onSuccess?.();
        } catch (error) {
            console.error('授权失败:', error);
        } finally {
            buttonLoading.value = false;
        }
    };

    /** 初始化数据 */
    const initData = async () => {
        await Promise.all([
            getDeptTreeSelect(),
            getUserListSelect()
        ]);
    };

    return {
        // 响应式数据
        deptOptions,
        userOptions,
        batchAuthDialog,
        batchAuthForm,
        authDialog,
        authForm,
        buttonLoading,

        // 方法
        handleUserFilter,
        handleDepartmentFilter,
        handleBatchAuth,
        cancelBatchAuth,
        submitBatchAuth,
        handleAuth,
        cancelAuth,
        submitAuth,
        initData
    };
}
