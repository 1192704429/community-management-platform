package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.HousesDTO;
import com.community.api.service.HousesService;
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
* @description: 房源信息对外接口层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@RestController
@RequestMapping("/houses")
public class HousesController extends BaseController<HousesService, HousesDTO> {


    @Override
    @Resource(name = "housesService")
    protected void setBaseService(HousesService housesService) {
        this.baseService = housesService;
    }

    /**
    * 默认分页查询
    * @param housesDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody HousesDTO housesDTO) {
        return ReturnMsg.ok(baseService.basePage(housesDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param housesDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody HousesDTO housesDTO) {
        return ReturnMsg.ok(baseService.findList(housesDTO));
    }

    @Override
    protected void beforeSave(HousesDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

