package com.revopoint.cloud.bmsys.global.service;

import com.revopoint.cloud.bmsys.global.domain.vo.GlobalAreaDomainVo;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalAreaDomainBo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 地区域名对应Service接口
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
public interface IGlobalAreaDomainService {

    /**
     * 查询地区域名对应
     *
     * @param areaCode 主键
     * @return 地区域名对应
     */
    GlobalAreaDomainVo queryById(String areaCode);

    /**
     * 分页查询地区域名对应列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 地区域名对应分页列表
     */
    TableDataInfo<GlobalAreaDomainVo> queryPageList(GlobalAreaDomainBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的地区域名对应列表
     *
     * @param bo 查询条件
     * @return 地区域名对应列表
     */
    List<GlobalAreaDomainVo> queryList(GlobalAreaDomainBo bo);

    /**
     * 新增地区域名对应
     *
     * @param bo 地区域名对应
     * @return 是否新增成功
     */
    Boolean insertByBo(GlobalAreaDomainBo bo);

    /**
     * 修改地区域名对应
     *
     * @param bo 地区域名对应
     * @return 是否修改成功
     */
    Boolean updateByBo(GlobalAreaDomainBo bo);

    /**
     * 校验并批量删除地区域名对应信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
}
