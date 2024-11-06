package com.revopoint.cloud.bmsys.user.service;

import com.revopoint.cloud.bmsys.user.domain.vo.UserActivityLogVo;
import com.revopoint.cloud.bmsys.user.domain.bo.UserActivityLogBo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 用户日志Service接口
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
public interface IUserActivityLogService {

    /**
     * 查询用户日志
     *
     * @param id 主键
     * @return 用户日志
     */
    UserActivityLogVo queryById(String id);

    /**
     * 分页查询用户日志列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户日志分页列表
     */
    TableDataInfo<UserActivityLogVo> queryPageList(UserActivityLogBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户日志列表
     *
     * @param bo 查询条件
     * @return 用户日志列表
     */
    List<UserActivityLogVo> queryList(UserActivityLogBo bo);

    /**
     * 新增用户日志
     *
     * @param bo 用户日志
     * @return 是否新增成功
     */
    Boolean insertByBo(UserActivityLogBo bo);

    /**
     * 修改用户日志
     *
     * @param bo 用户日志
     * @return 是否修改成功
     */
    Boolean updateByBo(UserActivityLogBo bo);

    /**
     * 校验并批量删除用户日志信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
