package com.revopoint.ai.agent.bmsys.common.core.service;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 通用 部门服务
 *
 * @author Lion Li
 */
public interface DeptService {


    // 是否正常同步钉部门数据
    final AtomicBoolean isSyncing = new AtomicBoolean(false);

    /**
     * 通过部门ID查询部门名称
     *
     * @param deptIds 部门ID串逗号分隔
     * @return 部门名称串逗号分隔
     */
    String selectDeptNameByIds(String deptIds);


}
