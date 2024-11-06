package com.revopoint.cloud.bmsys.global.service.impl;

import com.revopoint.cloud.bmsys.common.core.service.CloudNotifyService;
import com.revopoint.cloud.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.cloud.bmsys.common.core.utils.StringUtils;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalConfigBo;
import com.revopoint.cloud.bmsys.global.domain.vo.GlobalConfigVo;
import com.revopoint.cloud.bmsys.global.domain.GlobalConfig;
import com.revopoint.cloud.bmsys.global.mapper.GlobalConfigMapper;
import com.revopoint.cloud.bmsys.global.service.IGlobalConfigService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 全局配置Service业务层处理
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@RequiredArgsConstructor
@Service
public class GlobalConfigServiceImpl implements IGlobalConfigService {

    private final GlobalConfigMapper baseMapper;


    @Resource
    CloudNotifyService cloudNotifyService;


    /**
     * 查询全局配置
     *
     * @param id 主键
     * @return 全局配置
     */
    @Override
    public GlobalConfigVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询全局配置
     *
     * @param key 配置名
     * @return 全局配置
     */
    @Override
    public String queryByKey(String key, String defaultVal) {
        GlobalConfigVo config = baseMapper.selectVoOne(
                new LambdaQueryWrapper<GlobalConfig>()
                        .eq(GlobalConfig::getConfigKey, key)
        );
        return config == null ? defaultVal : config.getConfigValue();
    }

    /**
     * 分页查询全局配置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 全局配置分页列表
     */
    @Override
    public TableDataInfo<GlobalConfigVo> queryPageList(GlobalConfigBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<GlobalConfig> lqw = buildQueryWrapper(bo);
        Page<GlobalConfigVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的全局配置列表
     *
     * @param bo 查询条件
     * @return 全局配置列表
     */
    @Override
    public List<GlobalConfigVo> queryList(GlobalConfigBo bo) {
        LambdaQueryWrapper<GlobalConfig> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<GlobalConfig> buildQueryWrapper(GlobalConfigBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<GlobalConfig> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getConfigKey()), GlobalConfig::getConfigKey, bo.getConfigKey());
        lqw.like(StringUtils.isNotBlank(bo.getConfigValue()), GlobalConfig::getConfigValue, bo.getConfigValue());
        lqw.like(StringUtils.isNotBlank(bo.getDescription()), GlobalConfig::getDescription, bo.getDescription());
        return lqw;
    }

    /**
     * 新增全局配置
     *
     * @param bo 全局配置
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(GlobalConfigBo bo) {
        GlobalConfig add = MapstructUtils.convert(bo, GlobalConfig.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;

        return flag;
    }

    /**
     * 修改全局配置
     *
     * @param bo 全局配置
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(GlobalConfigBo bo) {
        GlobalConfig update = MapstructUtils.convert(bo, GlobalConfig.class);
        validEntityBeforeSave(update);
        int i = baseMapper.updateById(update);
        if (i > 0) {
            cloudNotifyService.configUpdate(bo.getConfigKey());
        }
        return i > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(GlobalConfig entity) {
        if (StringUtils.isBlank(entity.getCacheFlag())) {
            entity.setCacheFlag("Y");
        }

        if (StringUtils.isBlank(entity.getVisibleFlag())) {
            entity.setVisibleFlag("Y");
        }

        if (StringUtils.isBlank(entity.getDataType())) {
            entity.setVisibleFlag("S");
        }
    }

    /**
     * 校验并批量删除全局配置信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
