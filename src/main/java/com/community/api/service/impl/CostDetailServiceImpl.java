package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.CostDetailDao;
import com.community.api.dto.CostDetailDTO;
import com.community.api.service.CostDetailService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 缴费详情业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("costDetailService")
public class CostDetailServiceImpl extends ServiceImpl<CostDetailDao, CostDetailDTO> implements CostDetailService {

    @Override
    public Page<CostDetailDTO> basePage(CostDetailDTO costDetailDTO) {
        if (null != costDetailDTO.getCurrent() && null != costDetailDTO.getPageSize())
            costDetailDTO.setCurrent((costDetailDTO.getCurrent() - 1) * costDetailDTO.getPageSize());
        List<CostDetailDTO> list = this.baseMapper.findList(costDetailDTO);
        int count = this.baseMapper.findPageCount(costDetailDTO);
        Page<CostDetailDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<CostDetailDTO> findList(CostDetailDTO costDetailDTO) {
        return this.baseMapper.findList(costDetailDTO);
    }

}
