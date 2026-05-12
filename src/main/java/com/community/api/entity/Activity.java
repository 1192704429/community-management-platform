package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 活动列表实体类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Activity extends BaseEntity {

    /**
    * 活动编号
    */
    private Long id;
    /**
    * 活动名称
    */
    private String acName;
    /**
    * 活动简介
    */
    private String acInfo;
    /**
    * 活动内容
    */
    private String acContent;
    /**
    * 开始时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;
    /**
    * 结束时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 活动地点
    */
    private String acLocation;

    private String acImg;


}
