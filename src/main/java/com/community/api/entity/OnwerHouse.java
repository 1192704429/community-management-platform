package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 出租房源实体类
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OnwerHouse extends BaseEntity {

    /**
    * 房源编号
    */
    private Long id;
    /**
    * 房源地址
    */
    private String location;
    /**
    * 详细信息
    */
    private String detail;
    /**
    * 封面图片
    */
    private String coverImg;
    /**
    * 详细图片
    */
    private String detailImg;
    /**
    * 租金
    */
    private String price;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 业主编号
    */
    private Long ownerId;
    /**
    * 状态
    */
    private Integer status;


}
