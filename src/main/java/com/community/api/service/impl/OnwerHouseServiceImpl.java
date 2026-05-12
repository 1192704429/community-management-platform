package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.OnwerHouseDao;
import com.community.api.dto.OnwerHouseDTO;
import com.community.api.service.OnwerHouseService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 出租房源业务层实现类
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
@Service("onwerHouseService")
public class OnwerHouseServiceImpl extends ServiceImpl<OnwerHouseDao, OnwerHouseDTO> implements OnwerHouseService {

    @Override
    public Page<OnwerHouseDTO> basePage(OnwerHouseDTO onwerHouseDTO) {
        if (null != onwerHouseDTO.getCurrent() && null != onwerHouseDTO.getPageSize())
            onwerHouseDTO.setCurrent((onwerHouseDTO.getCurrent() - 1) * onwerHouseDTO.getPageSize());
        List<OnwerHouseDTO> list = this.baseMapper.findList(onwerHouseDTO);
        int count = this.baseMapper.findPageCount(onwerHouseDTO);
        Page<OnwerHouseDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<OnwerHouseDTO> findList(OnwerHouseDTO onwerHouseDTO) {
        return this.baseMapper.findList(onwerHouseDTO);
    }

}
