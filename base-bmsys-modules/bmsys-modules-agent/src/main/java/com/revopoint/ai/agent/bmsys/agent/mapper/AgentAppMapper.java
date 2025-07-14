package com.revopoint.ai.agent.bmsys.agent.mapper;

import com.revopoint.ai.agent.bmsys.agent.domain.AgentApp;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.AgentAppVo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;

/**
 * 通用智能体APPMapper接口
 *
 * @author Jian Zhang
 * @date 2025-05-07
 */
@Mapper
public interface AgentAppMapper extends BaseMapperPlus<AgentApp, AgentAppVo> {

}
