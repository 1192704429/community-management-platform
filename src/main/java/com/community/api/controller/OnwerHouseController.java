package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.OnwerHouseDTO;
import com.community.api.service.OnwerHouseService;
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
* @description: 出租房源对外接口层
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
@RestController
@RequestMapping("/onwerHouse")
public class OnwerHouseController extends BaseController<OnwerHouseService, OnwerHouseDTO> {


    @Override
    @Resource(name = "onwerHouseService")
    protected void setBaseService(OnwerHouseService onwerHouseService) {
        this.baseService = onwerHouseService;
    }

    /**
    * 默认分页查询
    * @param onwerHouseDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody OnwerHouseDTO onwerHouseDTO) {
        return ReturnMsg.ok(baseService.basePage(onwerHouseDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param onwerHouseDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody OnwerHouseDTO onwerHouseDTO) {
        return ReturnMsg.ok(baseService.findList(onwerHouseDTO));
    }

    @Override
    protected void beforeSave(OnwerHouseDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

