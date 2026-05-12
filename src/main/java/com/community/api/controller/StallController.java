package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.StallDTO;
import com.community.api.service.StallService;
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
* @description: 车位详情对外接口层
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
@RestController
@RequestMapping("/stall")
public class StallController extends BaseController<StallService, StallDTO> {


    @Override
    @Resource(name = "stallService")
    protected void setBaseService(StallService stallService) {
        this.baseService = stallService;
    }

    /**
    * 默认分页查询
    * @param stallDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody StallDTO stallDTO) {
        return ReturnMsg.ok(baseService.basePage(stallDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param stallDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody StallDTO stallDTO) {
        return ReturnMsg.ok(baseService.findList(stallDTO));
    }

    @Override
    protected void beforeSave(StallDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

