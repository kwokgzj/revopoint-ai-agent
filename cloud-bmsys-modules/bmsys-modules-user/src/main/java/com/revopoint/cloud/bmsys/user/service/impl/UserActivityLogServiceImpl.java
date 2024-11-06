package com.revopoint.cloud.bmsys.user.service.impl;

import com.revopoint.cloud.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.cloud.bmsys.common.core.utils.StringUtils;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.revopoint.cloud.bmsys.user.domain.bo.UserActivityLogBo;
import com.revopoint.cloud.bmsys.user.domain.vo.UserActivityLogVo;
import com.revopoint.cloud.bmsys.user.domain.UserActivityLog;
import com.revopoint.cloud.bmsys.user.mapper.UserActivityLogMapper;
import com.revopoint.cloud.bmsys.user.service.IUserActivityLogService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户日志Service业务层处理
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@RequiredArgsConstructor
@Service
public class UserActivityLogServiceImpl implements IUserActivityLogService {

    private final UserActivityLogMapper baseMapper;

    /**
     * 查询用户日志
     *
     * @param id 主键
     * @return 用户日志
     */
    @Override
    public UserActivityLogVo queryById(String id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询用户日志列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户日志分页列表
     */
    @Override
    public TableDataInfo<UserActivityLogVo> queryPageList(UserActivityLogBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UserActivityLog> lqw = buildQueryWrapper(bo);
        Page<UserActivityLogVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的用户日志列表
     *
     * @param bo 查询条件
     * @return 用户日志列表
     */
    @Override
    public List<UserActivityLogVo> queryList(UserActivityLogBo bo) {
        LambdaQueryWrapper<UserActivityLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UserActivityLog> buildQueryWrapper(UserActivityLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UserActivityLog> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUid() != null, UserActivityLog::getUid, bo.getUid());
        lqw.eq(StringUtils.isNotBlank(bo.getActType()), UserActivityLog::getActType, bo.getActType());
        lqw.like(StringUtils.isNotBlank(bo.getActDesc()), UserActivityLog::getActDesc, bo.getActDesc());
        lqw.like(StringUtils.isNotBlank(bo.getIp()), UserActivityLog::getIp, bo.getIp());
        lqw.eq(StringUtils.isNotBlank(bo.getIpArea()), UserActivityLog::getIpArea, bo.getIpArea());
        lqw.like(StringUtils.isNotBlank(bo.getOsType()), UserActivityLog::getOsType, bo.getOsType());
        lqw.like(StringUtils.isNotBlank(bo.getOsVersion()), UserActivityLog::getOsVersion, bo.getOsVersion());
        lqw.like(StringUtils.isNotBlank(bo.getSoftware()), UserActivityLog::getSoftware, bo.getSoftware());
        lqw.like(StringUtils.isNotBlank(bo.getSoftwareVersion()), UserActivityLog::getSoftwareVersion, bo.getSoftwareVersion());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
            UserActivityLog::getCreateTime ,params.get("beginCreateTime"), params.get("endCreateTime"));
        lqw.eq(StringUtils.isNotBlank(bo.getDzone()), UserActivityLog::getDzone, bo.getDzone());

        lqw.orderByDesc(UserActivityLog::getCreateTime);
        return lqw;
    }

    /**
     * 新增用户日志
     *
     * @param bo 用户日志
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UserActivityLogBo bo) {
        UserActivityLog add = MapstructUtils.convert(bo, UserActivityLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改用户日志
     *
     * @param bo 用户日志
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UserActivityLogBo bo) {
        UserActivityLog update = MapstructUtils.convert(bo, UserActivityLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UserActivityLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除用户日志信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
