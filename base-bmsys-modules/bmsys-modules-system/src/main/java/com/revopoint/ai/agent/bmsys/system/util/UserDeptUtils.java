/**********************************************************************************
 *   Copyright (C)2014-2025 Revopoint 3D Technologies Inc.All rights reserved.
 *
 *   @file UserDeptUtils.java
 *   @brief 用户部门工具
 *
 *   @author zhangjian
 *   @version 1.0.0
 *   @date 2025-03-27
 *
 *----------------------------------------------------------------------------------
 *   Change History:
 *   <Date>      | <Version>  | <Author>     | <Description>
 *----------------------------------------------------------------------------------
 *  2025-03-27   | 1.0.0      | zhangjian    | Create File.
 *----------------------------------------------------------------------------------
 **********************************************************************************/


package com.revopoint.ai.agent.bmsys.system.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * 用户部门工具
 *
 * @author zhangjian
 * @date 2025/03/27 10:42
 **/
public class UserDeptUtils {

    /**
     * 获取主部门ID
     * @param deptIdsStr 部门ID列表
     * @return
     */
    public static Long getMainDeptId(String deptIdsStr) {
        if (ObjectUtil.isNotNull(deptIdsStr)) {
            long[] deptIds = StrUtil.splitToLong(deptIdsStr, ",");
            if (deptIds.length > 0) {
                return deptIds[0];
            }
        }
        return null;
    }


    public static Long[] getLongDeptIds(String deptIdsStr){
        if (ObjectUtil.isNotNull(deptIdsStr)) {
            long[] deptIds = StrUtil.splitToLong(deptIdsStr, ",");
            return Arrays.stream(deptIds).boxed().toArray(Long[]::new);
        }
        return new Long[0];
    }


    public static Collection<Long> getLongCollectDeptIds(String deptIdsStr){
        if (ObjectUtil.isNotNull(deptIdsStr)) {
            long[] deptIds = StrUtil.splitToLong(deptIdsStr, ",");
            return Arrays.stream(deptIds).boxed().collect(Collectors.toSet());
        }
        return CollUtil.newHashSet();
    }

}
