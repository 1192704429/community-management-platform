package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.CostTypeDTO;
import com.community.api.service.CostTypeService;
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
* @description: 费用类型对外接口层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@RestController
@RequestMapping("/costType")
public class CostTypeController extends BaseController<CostTypeService, CostTypeDTO> {


    @Override
    @Resource(name = "costTypeService")
    protected void setBaseService(CostTypeService costTypeService) {
        this.baseService = costTypeService;
    }

    /**
    * 默认分页查询
    * @param costTypeDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody CostTypeDTO costTypeDTO) {
        return ReturnMsg.ok(baseService.basePage(costTypeDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param costTypeDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody CostTypeDTO costTypeDTO) {
        return ReturnMsg.ok(baseService.findList(costTypeDTO));
    }

    @Override
    protected void beforeSave(CostTypeDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

