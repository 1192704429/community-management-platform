package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 房源信息实体类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Houses extends BaseEntity {

    /**
    * 房源编号
    */
    private Long id;
    /**
    * 房号
    */
    private String houseNum;
    /**
    * 备注
    */
    private String remark;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
