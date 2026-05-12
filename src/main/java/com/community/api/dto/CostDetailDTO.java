package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity. CostDetail;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 缴费详情数据传输层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@ToString
@TableName("cost_detail")
public class CostDetailDTO extends CostDetail {

    /**
    * 房号
    */
    @TableField(exist = false)
    private String houseNum;
    /**
    * 费用类型
    */
    @TableField(exist = false)
    private Long typeId;
    /**
    * 需缴费金额
    */
    @TableField(exist = false)
    private String priceOne;

    @TableField(exist = false)
    private String title;


}
