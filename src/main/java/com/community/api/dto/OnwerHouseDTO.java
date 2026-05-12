package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity. OnwerHouse;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 出租房源数据传输层
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
@Data
@ToString
@TableName("onwer_house")
public class OnwerHouseDTO extends OnwerHouse {

    /**
    * 业主姓名
    */
    @TableField(exist = false)
    private String nickname;
    /**
    * 头像
    */
    @TableField(exist = false)
    private String headerImg;
    /**
    * 联系方式
    */
    @TableField(exist = false)
    private String tel;

}
