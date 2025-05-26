package com.revopoint.ai.agent.bmsys.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户部门关联对象 sys_user_dept
 *
 * @author Jian Zhang
 * @date 2025-03-26
 */
@Data
@TableName("sys_user_dept")
public class SysUserDept implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @TableId(value = "user_id")
    private Long userId;

    /**
     * 部门ID
     */
    @TableId(value = "dept_id")
    private Long deptId;


}
