package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 车位详情实体类
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Stall extends BaseEntity {

    /**
    * 车位编号
    */
    private Long id;
    /**
    * 车位名称
    */
    private String stallName;
    /**
    * 车位价格
    */
    private String price;
    /**
    * 价格单位
    */
    private String stallUnit;
    /**
    * 业主编号
    */
    private Long onwerId;
    /**
    * 车位图片
    */
    private String stallImg;
    /**
    * 车位状态
    */
    private Integer status;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
