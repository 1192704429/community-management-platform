package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 轮播图实体类
* @author: wuming
* @create: 2023.05.19 10:47:23
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Banner extends BaseEntity {

    /**
    * 轮播图编号
    */
    private Long id;
    /**
    * 图片地址
    */
    private String imgUrl;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
