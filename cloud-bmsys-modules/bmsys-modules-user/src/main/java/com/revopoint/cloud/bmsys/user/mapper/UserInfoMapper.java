package com.revopoint.cloud.bmsys.user.mapper;

import cn.hutool.json.JSONObject;
import com.revopoint.cloud.bmsys.user.domain.UserInfo;
import com.revopoint.cloud.bmsys.user.domain.vo.UserCountStatisticsVo;
import com.revopoint.cloud.bmsys.user.domain.vo.UserInfoVo;
import com.revopoint.cloud.bmsys.common.mybatis.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 用户信息Mapper接口
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
public interface UserInfoMapper extends BaseMapperPlus<UserInfo, UserInfoVo> {

    List<JSONObject> countByDZone();
}
