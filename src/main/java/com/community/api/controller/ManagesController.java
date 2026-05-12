package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.ManagesDTO;
import com.community.api.service.ManagesService;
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
* @description: 管理员列表对外接口层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@RestController
@RequestMapping("/manages")
public class ManagesController extends BaseController<ManagesService, ManagesDTO> {


    @Override
    @Resource(name = "managesService")
    protected void setBaseService(ManagesService managesService) {
        this.baseService = managesService;
    }

    /**
    * 默认分页查询
    * @param managesDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody ManagesDTO managesDTO) {
        return ReturnMsg.ok(baseService.basePage(managesDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param managesDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody ManagesDTO managesDTO) {
        return ReturnMsg.ok(baseService.findList(managesDTO));
    }

    @Override
    protected void beforeSave(ManagesDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

