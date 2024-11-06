package com.revopoint.cloud.bmsys.global.service.impl;

import com.revopoint.cloud.bmsys.common.core.service.CloudNotifyService;
import com.revopoint.cloud.bmsys.common.core.utils.MapstructUtils;
import com.revopoint.cloud.bmsys.common.core.utils.StringUtils;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.revopoint.cloud.bmsys.global.service.IGlobalConfigService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalAreaDomainBo;
import com.revopoint.cloud.bmsys.global.domain.vo.GlobalAreaDomainVo;
import com.revopoint.cloud.bmsys.global.domain.GlobalAreaDomain;
import com.revopoint.cloud.bmsys.global.mapper.GlobalAreaDomainMapper;
import com.revopoint.cloud.bmsys.global.service.IGlobalAreaDomainService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 地区域名对应Service业务层处理
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class GlobalAreaDomainServiceImpl implements IGlobalAreaDomainService {

    private final GlobalAreaDomainMapper baseMapper;

    private final IGlobalConfigService globalConfigService;


    @Resource
    CloudNotifyService cloudNotifyService;

    /**
     * 查询地区域名对应
     *
     * @param areaCode 主键
     * @return 地区域名对应
     */
    @Override
    public GlobalAreaDomainVo queryById(String areaCode) {
        return baseMapper.selectVoById(areaCode);
    }

    /**
     * 分页查询地区域名对应列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 地区域名对应分页列表
     */
    @Override
    public TableDataInfo<GlobalAreaDomainVo> queryPageList(GlobalAreaDomainBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<GlobalAreaDomain> lqw = buildQueryWrapper(bo);
        Page<GlobalAreaDomainVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的地区域名对应列表
     *
     * @param bo 查询条件
     * @return 地区域名对应列表
     */
    @Override
    public List<GlobalAreaDomainVo> queryList(GlobalAreaDomainBo bo) {
        LambdaQueryWrapper<GlobalAreaDomain> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<GlobalAreaDomain> buildQueryWrapper(GlobalAreaDomainBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<GlobalAreaDomain> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getAreaCode()), GlobalAreaDomain::getAreaCode, bo.getAreaCode());
        lqw.like(StringUtils.isNotBlank(bo.getDomain()), GlobalAreaDomain::getDomain, bo.getDomain());
        lqw.eq(StringUtils.isNotBlank(bo.getDzone()), GlobalAreaDomain::getDzone, bo.getDzone());
        return lqw;
    }

    /**
     * 新增地区域名对应
     *
     * @param bo 地区域名对应
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(GlobalAreaDomainBo bo) {
        GlobalAreaDomain add = MapstructUtils.convert(bo, GlobalAreaDomain.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setAreaCode(add.getAreaCode());
            cloudNotifyService.areaUpdate(bo.getAreaCode());
        }
        return flag;
    }

    /**
     * 修改地区域名对应
     *
     * @param bo 地区域名对应
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(GlobalAreaDomainBo bo) {
        GlobalAreaDomain update = MapstructUtils.convert(bo, GlobalAreaDomain.class);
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
    private void validEntityBeforeSave(GlobalAreaDomain entity) {
        //TODO 这里填充正确的域名
        String domain = globalConfigService.queryByKey("DOMAIN." + entity.getDzone().toUpperCase(), null);
        if (domain == null) {
            // 填充默认的
            GlobalAreaDomain aDefault = baseMapper.selectOne(new LambdaQueryWrapper<GlobalAreaDomain>()
                    .eq(GlobalAreaDomain::getAreaCode, "DEFAULT")
            );
            domain = aDefault.getDomain();
            log.info("未找到地区（{}）域名数据区({})对应的域名，使用默认域名：{}", entity.getAreaCode(), entity.getDzone(), domain);
        }
        entity.setDomain(domain);
    }

    /**
     * 校验并批量删除地区域名对应信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if (isValid) {
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        int i = baseMapper.deleteBatchIds(ids);
        if (i > 0) {
            for (String id : ids) {
                cloudNotifyService.areaUpdate(id);
            }
        }
        return i > 0;
    }
}
