package com.revopoint.cloud.bmsys.global.service;

import com.revopoint.cloud.bmsys.global.domain.vo.GlobalConfigVo;
import com.revopoint.cloud.bmsys.global.domain.bo.GlobalConfigBo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.cloud.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 全局配置Service接口
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
public interface IGlobalConfigService {

    /**
     * 查询全局配置
     *
     * @param id 主键
     * @return 全局配置
     */
    GlobalConfigVo queryById(Long id);


    /**
     * 查询全局配置
     *
     * @param key        配置名
     * @param defaultVal 默认值
     * @return 全局配置
     */
    String queryByKey(String key, String defaultVal);

    /**
     * 分页查询全局配置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 全局配置分页列表
     */
    TableDataInfo<GlobalConfigVo> queryPageList(GlobalConfigBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的全局配置列表
     *
     * @param bo 查询条件
     * @return 全局配置列表
     */
    List<GlobalConfigVo> queryList(GlobalConfigBo bo);

    /**
     * 新增全局配置
     *
     * @param bo 全局配置
     * @return 是否新增成功
     */
    Boolean insertByBo(GlobalConfigBo bo);

    /**
     * 修改全局配置
     *
     * @param bo 全局配置
     * @return 是否修改成功
     */
    Boolean updateByBo(GlobalConfigBo bo);

    /**
     * 校验并批量删除全局配置信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
