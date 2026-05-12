package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.CostRecordsDao;
import com.community.api.dto.CostRecordsDTO;
import com.community.api.service.CostRecordsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 缴费记录业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("costRecordsService")
public class CostRecordsServiceImpl extends ServiceImpl<CostRecordsDao, CostRecordsDTO> implements CostRecordsService {

    @Override
    public Page<CostRecordsDTO> basePage(CostRecordsDTO costRecordsDTO) {
        if (null != costRecordsDTO.getCurrent() && null != costRecordsDTO.getPageSize())
            costRecordsDTO.setCurrent((costRecordsDTO.getCurrent() - 1) * costRecordsDTO.getPageSize());
        List<CostRecordsDTO> list = this.baseMapper.findList(costRecordsDTO);
        int count = this.baseMapper.findPageCount(costRecordsDTO);
        Page<CostRecordsDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<CostRecordsDTO> findList(CostRecordsDTO costRecordsDTO) {
        return this.baseMapper.findList(costRecordsDTO);
    }

}
