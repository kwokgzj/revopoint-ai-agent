package com.revopoint.cloud.bmsys.user.domain.vo;

import java.util.Date;

import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.revopoint.cloud.bmsys.user.domain.UserInfo;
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
 * 用户信息视图对象 user_info
 *
 * @author Jian Zhang
 * @date 2024-08-02
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UserInfo.class)
public class UserInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 内部ID
     */
    @ColumnWidth(20)
    @ExcelProperty(value = "内部ID")
    private String id;

    /**
     * 用户ID
     */
    @ColumnWidth(15)
    @ExcelProperty(value = "用户ID")
    private String userId;

    /**
     * 邮箱
     */
    @ExcelProperty(value = "邮箱")
    private String email;

    /**
     * 所在地区
     */
//    @ExcelProperty(value = "所在地区")
    private String areaCode;


    /**
     * 所在地区(中文)
     */
    @ExcelProperty(value = "地区")
    private String areaName;

    /**
     * 用户状态
     */
    @ExcelProperty(value = "用户状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "user_status")
    private String userStatus;

    /**
     * 注册时间
     */
    @ColumnWidth(20)
    @ExcelProperty(value = "注册时间")
    private Date registerTime;

    /**
     * 数据地区
     */
    @ExcelProperty(value = "数据区", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "zone_type")
    private String dzone;


}
