package com.community.api.entity;

import com.community.api.common.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 活动申请列表实体类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AcApply extends BaseEntity {

    /**
    * 活动申请编号
    */
    private Long id;
    /**
    * 申请用户编号
    */
    private Long userId;
    /**
    * 活动编号
    */
    private Long acId;
    /**
    * 状态
    */
    private Integer status;
    /**
    * 拒绝原因
    */
    private String cases;


}
