package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity. CostRecords;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 缴费记录数据传输层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@ToString
@TableName("cost_records")
public class CostRecordsDTO extends CostRecords {

    /**
    * 类型名称
    */
    @TableField(exist = false)
    private String typeName;

}
