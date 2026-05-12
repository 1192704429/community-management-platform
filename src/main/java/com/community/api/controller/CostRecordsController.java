package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.CostRecordsDTO;
import com.community.api.service.CostRecordsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.community.api.common.BaseSelectEntity;
import java.util.ArrayList;
import com.community.api.service.CostTypeService;
import com.community.api.dto.CostTypeDTO;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.community.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
* @description: 缴费记录对外接口层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@RestController
@RequestMapping("/costRecords")
public class CostRecordsController extends BaseController<CostRecordsService, CostRecordsDTO> {

    @Autowired
    private CostTypeService costTypeService;

    @Override
    @Resource(name = "costRecordsService")
    protected void setBaseService(CostRecordsService costRecordsService) {
        this.baseService = costRecordsService;
    }

    /**
    * 默认分页查询
    * @param costRecordsDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody CostRecordsDTO costRecordsDTO) {
        return ReturnMsg.ok(baseService.basePage(costRecordsDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param costRecordsDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody CostRecordsDTO costRecordsDTO) {
        return ReturnMsg.ok(baseService.findList(costRecordsDTO));
    }

    @Override
    protected void beforeSave(CostRecordsDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @GetMapping("/all/costType")
    public ReturnMsg allCostType() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<CostTypeDTO> dtos = costTypeService.list();
            for (CostTypeDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getTypeName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

}

