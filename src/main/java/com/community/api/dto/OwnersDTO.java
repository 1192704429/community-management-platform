package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity. Owners;
import lombok.Data;
import lombok.ToString;

/**
* @description: 业主列表数据传输层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@ToString
@TableName("owners")
public class OwnersDTO extends Owners {


}
