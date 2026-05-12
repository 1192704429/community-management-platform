package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.ApplyTypeDTO;
import com.community.api.service.ApplyTypeService;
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
* @description: 维修类型对外接口层
* @author: wuming
* @create: 2023.05.19 10:06:04
*/
@RestController
@RequestMapping("/applyType")
public class ApplyTypeController extends BaseController<ApplyTypeService, ApplyTypeDTO> {


    @Override
    @Resource(name = "applyTypeService")
    protected void setBaseService(ApplyTypeService applyTypeService) {
        this.baseService = applyTypeService;
    }

    /**
    * 默认分页查询
    * @param applyTypeDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody ApplyTypeDTO applyTypeDTO) {
        return ReturnMsg.ok(baseService.basePage(applyTypeDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param applyTypeDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody ApplyTypeDTO applyTypeDTO) {
        return ReturnMsg.ok(baseService.findList(applyTypeDTO));
    }

    @Override
    protected void beforeSave(ApplyTypeDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

