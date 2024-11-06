package com.revopoint.cloud.bmsys.global.service.impl;

import com.revopoint.cloud.bmsys.common.core.constant.CacheNames;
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
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalAreaBo;
import com.revopoint.cloud.bmsys.global.domain.vo.GlobalAreaVo;
import com.revopoint.cloud.bmsys.global.domain.GlobalArea;
import com.revopoint.cloud.bmsys.global.mapper.GlobalAreaMapper;
import com.revopoint.cloud.bmsys.global.service.IGlobalAreaService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 地区名称Service业务层处理
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@RequiredArgsConstructor
@Service
public class GlobalAreaServiceImpl implements IGlobalAreaService {

    private final GlobalAreaMapper baseMapper;

    @Resource
    CloudNotifyService cloudNotifyService;

    /**
     * 查询地区名称
     *
     * @param id 主键
     * @return 地区名称
     */
    @Override
    public GlobalAreaVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询地区名称列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 地区名称分页列表
     */
    @Override
    public TableDataInfo<GlobalAreaVo> queryPageList(GlobalAreaBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<GlobalArea> lqw = buildQueryWrapper(bo);
        Page<GlobalAreaVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的地区名称列表
     *
     * @param bo 查询条件
     * @return 地区名称列表
     */
    @Override
    public List<GlobalAreaVo> queryList(GlobalAreaBo bo) {
        LambdaQueryWrapper<GlobalArea> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<GlobalArea> buildQueryWrapper(GlobalAreaBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<GlobalArea> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getAreaCode()), GlobalArea::getAreaCode, bo.getAreaCode());
        lqw.like(StringUtils.isNotBlank(bo.getAreaName()), GlobalArea::getAreaName, bo.getAreaName());
        lqw.like(StringUtils.isNotBlank(bo.getAreaCnName()), GlobalArea::getAreaCnName, bo.getAreaCnName());
        lqw.eq(bo.getSort() != null, GlobalArea::getSort, bo.getSort());
        lqw.like(StringUtils.isNotBlank(bo.getLocale()), GlobalArea::getLocale, bo.getLocale());
        return lqw;
    }

    /**
     * 新增地区名称
     *
     * @param bo 地区名称
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(GlobalAreaBo bo) {
        GlobalArea add = MapstructUtils.convert(bo, GlobalArea.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
//        if (flag) {
//            bo.setId(add.getId());
//        }
        if (flag) {
            cloudNotifyService.areaUpdate(bo.getAreaCode());
        }
        return flag;
    }

    /**
     * 修改地区名称
     *
     * @param bo 地区名称
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(GlobalAreaBo bo) {
        GlobalArea update = MapstructUtils.convert(bo, GlobalArea.class);
        validEntityBeforeSave(update);
        int i = baseMapper.updateById(update);
        if (i > 0) {
            cloudNotifyService.areaUpdate(bo.getAreaCode());
        }
        return i > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(GlobalArea entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除地区名称信息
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
        List<GlobalArea> globalAreas = baseMapper.selectList(new LambdaQueryWrapper<GlobalArea>()
                .select(GlobalArea::getAreaCode)
                .in(GlobalArea::getId, ids)
        );
        int i = baseMapper.deleteBatchIds(ids);
        if (i > 0) {
            for (GlobalArea area : globalAreas) {
                cloudNotifyService.areaUpdate(area.getAreaCode());
            }
        }
        return i > 0;
    }

    /**
     * 查询地区中文名称列表
     *
     * @return
     */
    @Override
    @Cacheable(value = CacheNames.AREA_CN_LIST, key = "'queryCNList'")
    public List<GlobalAreaVo> queryCNList() {
        GlobalAreaBo bo = new GlobalAreaBo();
        bo.setLocale("ZH_CN");
        return queryList(bo);
    }
}
