package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 申请表实体类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Applys extends BaseEntity {

    /**
    * 申请编号
    */
    private Long id;
    /**
    * 房源编号
    */
    private Long homeId;
    /**
    * 详情图片
    */
    private String detailImg;
    private Long typeId;
    /**
    * 用户ID
    */
    private Long userId;
    /**
    * 详细信息
    */
    private String info;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 完成时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
    /**
    * 状态
    */
    private Integer status;
    /**
    * 取消备注
    */
    private String remark;


}
