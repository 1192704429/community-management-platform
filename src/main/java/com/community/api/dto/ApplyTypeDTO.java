package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity. ApplyType;
import lombok.Data;
import lombok.ToString;

/**
* @description: 维修类型数据传输层
* @author: wuming
* @create: 2023.05.19 10:06:04
*/
@Data
@ToString
@TableName("apply_type")
public class ApplyTypeDTO extends ApplyType {


}
