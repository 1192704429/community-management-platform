package com.community.api.entity;

import com.community.api.common.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

/**
* @description: 公告列表实体类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Notice extends BaseEntity {

    /**
    * 公告编号
    */
    private Long id;
    /**
    * 公告标题
    */
    private String ntTitle;
    /**
    * 公告简介
    */
    private String ntInfo;
    /**
    * 公告图片
    */
    private String ntBanner;
    /**
    * 公告内容
    */
    private String ntContent;
    /**
    * 状态
    */
    private Integer ntStatus;

    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

}
