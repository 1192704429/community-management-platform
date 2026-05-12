package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 维修类型实体类
* @author: wuming
* @create: 2023.05.19 10:06:04
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ApplyType extends BaseEntity {

    /**
    * 维修类型编号
    */
    private Long id;
    /**
    * 类型名称
    */
    private String typeName;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
