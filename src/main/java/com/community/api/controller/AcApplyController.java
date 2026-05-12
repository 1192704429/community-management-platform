package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.AcApplyDTO;
import com.community.api.service.AcApplyService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

import com.community.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;

/**
 * @description: 活动申请列表对外接口层
 * @author: wuming
 * @create: 2023.04.10 10:26:59
 */
@RestController
@RequestMapping("/acApply")
public class AcApplyController extends BaseController<AcApplyService, AcApplyDTO> {


    @Override
    @Resource(name = "acApplyService")
    protected void setBaseService(AcApplyService acApplyService) {
        this.baseService = acApplyService;
    }

    /**
     * 默认分页查询
     *
     * @param acApplyDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody AcApplyDTO acApplyDTO) {
        return ReturnMsg.ok(baseService.basePage(acApplyDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param acApplyDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody AcApplyDTO acApplyDTO) {
        return ReturnMsg.ok(baseService.findList(acApplyDTO));
    }


    @Override
    protected void beforeSave(AcApplyDTO entity) throws Exception {
        Long acId = entity.getAcId();
        Long userId = entity.getUserId();
        AcApplyDTO acApplyDTO1 = new AcApplyDTO();
        acApplyDTO1.setUserId(userId);
        acApplyDTO1.setAcId(acId);
        List<AcApplyDTO> list = this.baseService.findList(acApplyDTO1);
        if (CollectionUtil.isNotEmpty(list)) throw new Exception("不能重复报名");
        super.beforeSave(entity);
    }
}

