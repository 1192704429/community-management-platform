package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity. Banner;
import lombok.Data;
import lombok.ToString;

/**
* @description: 轮播图数据传输层
* @author: wuming
* @create: 2023.05.19 10:47:23
*/
@Data
@ToString
@TableName("banner")
public class BannerDTO extends Banner {


}
