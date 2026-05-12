package com.community.api.entity;

import com.community.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 业主列表实体类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Owners extends BaseEntity {

    /**
    * 用户编号
    */
    private Long id;
    /**
    * 真实姓名
    */
    private String nickname;
    /**
    * 头像
    */
    private String headerImg;
    /**
    * 身份证号
    */
    private String idCard;
    /**
    * 联系方式
    */
    private String tel;
    /**
    * 家庭住址
    */
    private String localtion;
    /**
    * 性别
    */
    private Integer sex;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 用户名
    */
    private String username;
    /**
    * 密码
    */
    private String password;
    /**
    * 房源编号
    */
    private Long homeId;


}
