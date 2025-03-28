package com.revopoint.ai.agent.bmsys.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.revopoint.ai.agent.bmsys.common.mybatis.annotation.DataColumn;
import com.revopoint.ai.agent.bmsys.common.mybatis.annotation.DataPermission;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.mapper.BaseMapperPlus;
import com.revopoint.ai.agent.bmsys.system.domain.SysDept;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysDeptVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 部门管理 数据层
 *
 * @author Lion Li
 */
public interface SysDeptMapper extends BaseMapperPlus<SysDept, SysDeptVo> {

    /**
     * 查询部门管理数据
     *
     * @param queryWrapper 查询条件
     * @return 部门信息集合
     */
    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id")
    })
    List<SysDeptVo> selectDeptList(@Param(Constants.WRAPPER) Wrapper<SysDept> queryWrapper);

    @DataPermission({
        @DataColumn(key = "deptName", value = "dept_id")
    })
    long countDeptById(Long deptId);

    /**
     * 根据角色ID查询部门树信息
     *
     * @param roleId            角色ID
     * @param deptCheckStrictly 部门树选择项是否关联显示
     * @return 选中部门列表
     */
    List<Long> selectDeptListByRoleId(@Param("roleId") Long roleId, @Param("deptCheckStrictly") boolean deptCheckStrictly);

    /**
     * 根据部门ID查询所有子部门（包括自己）的ID列表
     * @param deptId 部门ID
     * @return
     */
    List<Long> getAllChildrenDeptId(@Param("deptId") Long deptId);
}
