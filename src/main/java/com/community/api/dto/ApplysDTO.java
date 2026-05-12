package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity.Applys;
import lombok.Data;
import lombok.ToString;

/**
 * @description: 申请表数据传输层
 * @author: wuming
 * @create: 2023.04.10 10:26:59
 */
@Data
@ToString
@TableName("applys")
public class ApplysDTO extends Applys {

    @TableField(exist = false)
    private String nickname;

    @TableField(exist = false)
    private String headerImg;

    @TableField(exist = false)
    private String houseNum;

    @TableField(exist = false)
    private String typeName;
}
