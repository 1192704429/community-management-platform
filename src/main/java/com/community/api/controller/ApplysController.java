package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.ApplysDTO;
import com.community.api.dto.OwnersDTO;
import com.community.api.service.ApplysService;
import com.community.api.service.OwnersService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

import com.community.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;

import java.util.Date;

/**
 * @description: 申请表对外接口层
 * @author: wuming
 * @create: 2023.04.10 10:26:59
 */
@RestController
@RequestMapping("/applys")
public class ApplysController extends BaseController<ApplysService, ApplysDTO> {

    @Autowired
    private OwnersService ownersService;

    @Override
    @Resource(name = "applysService")
    protected void setBaseService(ApplysService applysService) {
        this.baseService = applysService;
    }

    /**
     * 默认分页查询
     *
     * @param applysDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody ApplysDTO applysDTO) {
        return ReturnMsg.ok(baseService.basePage(applysDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param applysDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody ApplysDTO applysDTO) {
        return ReturnMsg.ok(baseService.findList(applysDTO));
    }

    @Override
    protected void beforeSave(ApplysDTO entity) throws Exception {
        OwnersDTO serviceById = ownersService.getById(entity.getUserId());
        if (serviceById == null || serviceById.getHomeId() == null) throw new Exception("请先完善个人信息,所属房号");
        entity.setHomeId(serviceById.getHomeId());
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @Override
    protected void beforeUpdate(ApplysDTO entity) throws Exception {
        if (entity.getStatus() == 2) {
            entity.setUpdateTime(new Date());
        }
        super.beforeUpdate(entity);
    }
}

