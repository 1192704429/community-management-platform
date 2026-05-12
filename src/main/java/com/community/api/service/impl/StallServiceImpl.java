package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.StallDao;
import com.community.api.dto.StallDTO;
import com.community.api.service.StallService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 车位详情业务层实现类
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
@Service("stallService")
public class StallServiceImpl extends ServiceImpl<StallDao, StallDTO> implements StallService {

    @Override
    public Page<StallDTO> basePage(StallDTO stallDTO) {
        if (null != stallDTO.getCurrent() && null != stallDTO.getPageSize())
            stallDTO.setCurrent((stallDTO.getCurrent() - 1) * stallDTO.getPageSize());
        List<StallDTO> list = this.baseMapper.findList(stallDTO);
        int count = this.baseMapper.findPageCount(stallDTO);
        Page<StallDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<StallDTO> findList(StallDTO stallDTO) {
        return this.baseMapper.findList(stallDTO);
    }

}
