package com.community.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.community.api.entity.AcApply;
import lombok.Data;
import lombok.ToString;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @description: 活动申请列表数据传输层
 * @author: wuming
 * @create: 2023.04.10 10:26:59
 */
@Data
@ToString
@TableName("ac_apply")
public class AcApplyDTO extends AcApply {

    /**
     * 活动名称
     */
    @TableField(exist = false)
    private String acName;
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

    @TableField(exist = false)
    private String acLocation;
    @TableField(exist = false)
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;
    @TableField(exist = false)
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;
}
