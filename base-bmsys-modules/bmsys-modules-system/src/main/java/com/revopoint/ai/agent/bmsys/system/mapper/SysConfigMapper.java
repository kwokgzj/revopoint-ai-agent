package com.revopoint.ai.agent.bmsys.system.mapper;

import com.revopoint.ai.agent.bmsys.common.mybatis.core.mapper.BaseMapperPlus;
import com.revopoint.ai.agent.bmsys.system.domain.SysConfig;
import com.revopoint.ai.agent.bmsys.system.domain.vo.SysConfigVo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 参数配置 数据层
 *
 * @author Lion Li
 */
@Mapper
public interface SysConfigMapper extends BaseMapperPlus<SysConfig, SysConfigVo> {

}
