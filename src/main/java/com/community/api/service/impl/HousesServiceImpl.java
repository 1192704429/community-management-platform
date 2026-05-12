package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.HousesDao;
import com.community.api.dto.HousesDTO;
import com.community.api.service.HousesService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 房源信息业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("housesService")
public class HousesServiceImpl extends ServiceImpl<HousesDao, HousesDTO> implements HousesService {

    @Override
    public Page<HousesDTO> basePage(HousesDTO housesDTO) {
        if (null != housesDTO.getCurrent() && null != housesDTO.getPageSize())
            housesDTO.setCurrent((housesDTO.getCurrent() - 1) * housesDTO.getPageSize());
        List<HousesDTO> list = this.baseMapper.findList(housesDTO);
        int count = this.baseMapper.findPageCount(housesDTO);
        Page<HousesDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<HousesDTO> findList(HousesDTO housesDTO) {
        return this.baseMapper.findList(housesDTO);
    }

}
