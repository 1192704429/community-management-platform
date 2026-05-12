package com.community.api.entity;

import com.community.api.common.BaseEntity;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * @description: 缴费记录实体类
 * @author: wuming
 * @create: 2023.04.10 10:26:59
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CostRecords extends BaseEntity {

    /**
     * 记录编号
     */
    private Long id;
    /**
     * 费用类型
     */
    private Long typeId;

    private String title;

    /**
     * 缴费金额
     */
    private String price;
    /**
     * 其他信息
     */
    private String remark;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
