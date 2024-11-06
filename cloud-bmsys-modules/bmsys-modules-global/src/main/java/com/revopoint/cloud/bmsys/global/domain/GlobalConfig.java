package com.revopoint.cloud.bmsys.global.domain;

import com.revopoint.cloud.bmsys.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 全局配置对象 global_config
 *
 * @author Jian Zhang
 * @date 2024-08-05
 */
@Data
@TableName("global_config")
public class GlobalConfig implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 自增主键
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 配置键名
     */
    private String configKey;

    /**
     * 配置内容
     */
    private String configValue;

    /**
     * 配置说明
     */
    private String description;

    /**
     * 系统参数标识：Y-在后台配置显示，N-不在后台配置显示
     */
    private String visibleFlag;

    /**
     * 数据类型：S-字符串，I-整数型，F-浮点型，T-时间型，D-日期型
     */
    private String dataType;

    /**
     * 是否需要缓存，Y-是，N-否
     */
    private String cacheFlag;


}
