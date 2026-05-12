package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.OwnersDTO;
import com.community.api.service.OwnersService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.community.api.common.BaseSelectEntity;
import java.util.ArrayList;
import com.community.api.service.HousesService;
import com.community.api.dto.HousesDTO;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.community.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
* @description: 业主列表对外接口层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@RestController
@RequestMapping("/owners")
public class OwnersController extends BaseController<OwnersService, OwnersDTO> {

    @Autowired
    private HousesService housesService;

    @Override
    @Resource(name = "ownersService")
    protected void setBaseService(OwnersService ownersService) {
        this.baseService = ownersService;
    }

    /**
    * 默认分页查询
    * @param ownersDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody OwnersDTO ownersDTO) {
        return ReturnMsg.ok(baseService.basePage(ownersDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param ownersDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody OwnersDTO ownersDTO) {
        return ReturnMsg.ok(baseService.findList(ownersDTO));
    }

    @Override
    protected void beforeSave(OwnersDTO entity) throws Exception {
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

}

