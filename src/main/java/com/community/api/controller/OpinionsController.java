package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.OpinionsDTO;
import com.community.api.service.OpinionsService;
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
* @description: 意见表对外接口层
* @author: wuming
* @create: 2023.05.19 13:49:29
*/
@RestController
@RequestMapping("/opinions")
public class OpinionsController extends BaseController<OpinionsService, OpinionsDTO> {


    @Override
    @Resource(name = "opinionsService")
    protected void setBaseService(OpinionsService opinionsService) {
        this.baseService = opinionsService;
    }

    /**
    * 默认分页查询
    * @param opinionsDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody OpinionsDTO opinionsDTO) {
        return ReturnMsg.ok(baseService.basePage(opinionsDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param opinionsDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody OpinionsDTO opinionsDTO) {
        return ReturnMsg.ok(baseService.findList(opinionsDTO));
    }

    @Override
    protected void beforeSave(OpinionsDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

