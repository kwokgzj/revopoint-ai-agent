package com.revopoint.cloud.bmsys.user.service;

import com.revopoint.cloud.bmsys.user.domain.vo.UserInfoVo;
import com.revopoint.cloud.bmsys.user.domain.bo.UserInfoBo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 用户信息Service接口
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
public interface IUserInfoService {

    /**
     * 查询用户信息
     *
     * @param id 主键
     * @return 用户信息
     */
    UserInfoVo queryById(String id);

    /**
     * 分页查询用户信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户信息分页列表
     */
    TableDataInfo<UserInfoVo> queryPageList(UserInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户信息列表
     *
     * @param bo 查询条件
     * @return 用户信息列表
     */
    List<UserInfoVo> queryList(UserInfoBo bo);

    /**
     * 新增用户信息
     *
     * @param bo 用户信息
     * @return 是否新增成功
     */
    Boolean insertByBo(UserInfoBo bo);

    /**
     * 修改用户信息
     *
     * @param bo 用户信息
     * @return 是否修改成功
     */
    Boolean updateByBo(UserInfoBo bo);

    /**
     * 校验并批量删除用户信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
