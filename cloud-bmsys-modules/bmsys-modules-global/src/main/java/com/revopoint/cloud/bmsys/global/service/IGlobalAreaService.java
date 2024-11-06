package com.revopoint.cloud.bmsys.global.service;

import com.revopoint.cloud.bmsys.common.core.domain.R;
import com.revopoint.cloud.bmsys.global.domain.vo.GlobalAreaVo;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalAreaBo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 地区名称Service接口
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
public interface IGlobalAreaService {

    /**
     * 查询地区名称
     *
     * @param id 主键
     * @return 地区名称
     */
    GlobalAreaVo queryById(Long id);

    /**
     * 分页查询地区名称列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 地区名称分页列表
     */
    TableDataInfo<GlobalAreaVo> queryPageList(GlobalAreaBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的地区名称列表
     *
     * @param bo 查询条件
     * @return 地区名称列表
     */
    List<GlobalAreaVo> queryList(GlobalAreaBo bo);

    /**
     * 新增地区名称
     *
     * @param bo 地区名称
     * @return 是否新增成功
     */
    Boolean insertByBo(GlobalAreaBo bo);

    /**
     * 修改地区名称
     *
     * @param bo 地区名称
     * @return 是否修改成功
     */
    Boolean updateByBo(GlobalAreaBo bo);

    /**
     * 校验并批量删除地区名称信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 查询地区中文名称列表
     * @return
     */
    List<GlobalAreaVo> queryCNList();

}
