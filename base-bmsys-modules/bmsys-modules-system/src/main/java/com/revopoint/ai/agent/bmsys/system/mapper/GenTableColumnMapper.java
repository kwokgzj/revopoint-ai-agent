package com.revopoint.ai.agent.bmsys.system.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.mapper.BaseMapperPlus;
import com.revopoint.ai.agent.bmsys.system.domain.GenTableColumn;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 业务字段 数据层
 *
 * @author Lion Li
 */
@InterceptorIgnore(dataPermission = "true", tenantLine = "true")
public interface GenTableColumnMapper extends BaseMapperPlus<GenTableColumn, GenTableColumn> {
    /**
     * 根据表名称查询列信息
     *
     * @param tableName 表名称
     * @param dataName  数据源名称
     * @return 列信息
     */
    List<GenTableColumn> selectDbTableColumnsByName(@Param("tableName") String tableName, String dataName);

}
