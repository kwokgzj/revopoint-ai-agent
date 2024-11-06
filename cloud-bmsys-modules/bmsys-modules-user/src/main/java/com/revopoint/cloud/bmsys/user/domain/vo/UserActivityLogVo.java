package com.revopoint.cloud.bmsys.user.domain.vo;

import com.revopoint.cloud.bmsys.user.domain.UserActivityLog;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.revopoint.cloud.bmsys.common.excel.annotation.ExcelDictFormat;
import com.revopoint.cloud.bmsys.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 用户日志视图对象 user_activity_log
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UserActivityLog.class)
public class UserActivityLogVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private String id;

    /**
     * 用户ID
     */
    @ExcelProperty(value = "用户ID")
    private Long uid;

    /**
     * 类型
     */
    @ExcelProperty(value = "类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "userlog_active_type")
    private String actType;

    /**
     * 描述
     */
    @ExcelProperty(value = "描述")
    private String actDesc;

    /**
     * 操作IP
     */
    @ExcelProperty(value = "操作IP")
    private String ip;

    /**
     * 地区
     */
    @ExcelProperty(value = "地区")
    private String ipArea;

    /**
     * OS
     */
    @ExcelProperty(value = "OS")
    private String osType;

    /**
     * OS版本
     */
    @ExcelProperty(value = "OS版本")
    private String osVersion;

    /**
     * 软件
     */
    @ExcelProperty(value = "软件")
    private String software;

    /**
     * 软件版本
     */
    @ExcelProperty(value = "软件版本")
    private String softwareVersion;

    /**
     * 操作时间
     */
    @ExcelProperty(value = "操作时间")
    private Date createTime;

    /**
     * 数据地区
     */
    @ExcelProperty(value = "数据地区", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "zone_type")
    private String dzone;


}
