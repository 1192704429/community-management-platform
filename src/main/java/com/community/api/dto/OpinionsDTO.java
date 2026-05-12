package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity. Opinions;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 意见表数据传输层
* @author: wuming
* @create: 2023.05.19 13:49:29
*/
@Data
@ToString
@TableName("opinions")
public class OpinionsDTO extends Opinions {

    /**
    * 真实姓名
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
