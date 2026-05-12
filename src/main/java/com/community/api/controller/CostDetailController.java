package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.CostDetailDTO;
import com.community.api.service.CostDetailService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.community.api.common.BaseSelectEntity;
import java.util.ArrayList;
import com.community.api.service.HousesService;
import com.community.api.dto.HousesDTO;
import com.community.api.service.CostRecordsService;
import com.community.api.dto.CostRecordsDTO;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.community.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
 * @description: 缴费详情对外接口层
 * @author: wuming
 * @create: 2023.04.10 14:23:24
 */
@RestController
@RequestMapping("/costDetail")
public class CostDetailController extends BaseController<CostDetailService, CostDetailDTO> {

    @Autowired
    private HousesService housesService;
    @Autowired
    private CostRecordsService costRecordsService;

    @Override
    @Resource(name = "costDetailService")
    protected void setBaseService(CostDetailService costDetailService) {
        this.baseService = costDetailService;
    }

    /**
     * 默认分页查询
     * @param costDetailDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody CostDetailDTO costDetailDTO) {
        return ReturnMsg.ok(baseService.basePage(costDetailDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     * @param costDetailDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody CostDetailDTO costDetailDTO) {
        return ReturnMsg.ok(baseService.findList(costDetailDTO));
    }

    @Override
    protected void beforeSave(CostDetailDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @GetMapping("/all/houses")
    public ReturnMsg allHouses() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<HousesDTO> dtos = housesService.list();
        for (HousesDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getHouseNum());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

    @GetMapping("/all/costRecords")
    public ReturnMsg allCostRecords() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<CostRecordsDTO> dtos = costRecordsService.list();
        for (CostRecordsDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getTitle());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

}

