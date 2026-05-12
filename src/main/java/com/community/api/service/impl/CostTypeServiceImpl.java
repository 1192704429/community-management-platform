package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.CostTypeDao;
import com.community.api.dto.CostTypeDTO;
import com.community.api.service.CostTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 费用类型业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("costTypeService")
public class CostTypeServiceImpl extends ServiceImpl<CostTypeDao, CostTypeDTO> implements CostTypeService {

    @Override
    public Page<CostTypeDTO> basePage(CostTypeDTO costTypeDTO) {
        if (null != costTypeDTO.getCurrent() && null != costTypeDTO.getPageSize())
            costTypeDTO.setCurrent((costTypeDTO.getCurrent() - 1) * costTypeDTO.getPageSize());
        List<CostTypeDTO> list = this.baseMapper.findList(costTypeDTO);
        int count = this.baseMapper.findPageCount(costTypeDTO);
        Page<CostTypeDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<CostTypeDTO> findList(CostTypeDTO costTypeDTO) {
        return this.baseMapper.findList(costTypeDTO);
    }

}
