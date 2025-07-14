package com.revopoint.ai.agent.bmsys.agent.mapper;

import com.revopoint.ai.agent.bmsys.agent.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.agent.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;

/**
 * 智能体APP管理Mapper接口
 *
 * @author Jian Zhang
 * @date 2025-03-31
 */
@Mapper
public interface DifyAppMapper extends BaseMapperPlus<DifyApp, DifyAppVo> {

}
