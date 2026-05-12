package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.ApplyTypeDao;
import com.community.api.dto.ApplyTypeDTO;
import com.community.api.service.ApplyTypeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 维修类型业务层实现类
* @author: wuming
* @create: 2023.05.19 10:06:04
*/
@Service("applyTypeService")
public class ApplyTypeServiceImpl extends ServiceImpl<ApplyTypeDao, ApplyTypeDTO> implements ApplyTypeService {

    @Override
    public Page<ApplyTypeDTO> basePage(ApplyTypeDTO applyTypeDTO) {
        if (null != applyTypeDTO.getCurrent() && null != applyTypeDTO.getPageSize())
            applyTypeDTO.setCurrent((applyTypeDTO.getCurrent() - 1) * applyTypeDTO.getPageSize());
        List<ApplyTypeDTO> list = this.baseMapper.findList(applyTypeDTO);
        int count = this.baseMapper.findPageCount(applyTypeDTO);
        Page<ApplyTypeDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<ApplyTypeDTO> findList(ApplyTypeDTO applyTypeDTO) {
        return this.baseMapper.findList(applyTypeDTO);
    }

}
