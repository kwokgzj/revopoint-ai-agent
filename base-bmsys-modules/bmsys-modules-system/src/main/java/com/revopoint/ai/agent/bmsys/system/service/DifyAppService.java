package com.revopoint.ai.agent.bmsys.system.service;

import com.revopoint.ai.agent.bmsys.system.domain.DifyApp;
import com.revopoint.ai.agent.bmsys.system.domain.vo.DifyAppVo;
import com.revopoint.ai.agent.bmsys.system.domain.bo.DifyAppBo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.TableDataInfo;
import com.revopoint.ai.agent.bmsys.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 智能体APP管理Service接口
 *
 * @author Jian Zhang
 * @date 2025-03-31
 */
public interface DifyAppService {

    /**
     * 查询智能体APP管理
     *
     * @param id 主键
     * @return 智能体APP管理
     */
    DifyAppVo queryById(Long id);

    /**
     * 分页查询智能体APP管理列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 智能体APP管理分页列表
     */
    TableDataInfo<DifyAppVo> queryPageList(DifyAppBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的智能体APP管理列表
     *
     * @param bo 查询条件
     * @return 智能体APP管理列表
     */
    List<DifyAppVo> queryList(DifyAppBo bo);

    /**
     * 新增智能体APP管理
     *
     * @param bo 智能体APP管理
     * @return 是否新增成功
     */
    Boolean insertByBo(DifyAppBo bo);

    /**
     * 修改智能体APP管理
     *
     * @param bo 智能体APP管理
     * @return 是否修改成功
     */
    Boolean updateByBo(DifyAppBo bo);

    /**
     * 校验并批量删除智能体APP管理信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 同步智能体列表
     *
     * @param workspace
     */
    void syncApp(String workspace);

    /**
     * 获取启用的智能体
     *
     * @return
     */
    List<DifyAppVo> getEnableApps();


    /**
     * 通过appcode查询智能体
     *
     * @param appCode 智能体编码
     * @return
     */
    DifyAppVo getByAppCode(String appCode);

}
