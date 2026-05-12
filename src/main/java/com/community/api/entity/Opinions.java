package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 意见表实体类
* @author: wuming
* @create: 2023.05.19 13:49:29
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Opinions extends BaseEntity {

    /**
    * 意见编号
    */
    private Long id;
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


}
