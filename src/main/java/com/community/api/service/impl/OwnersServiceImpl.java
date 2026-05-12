package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.OwnersDao;
import com.community.api.dto.OwnersDTO;
import com.community.api.service.OwnersService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 业主列表业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("ownersService")
public class OwnersServiceImpl extends ServiceImpl<OwnersDao, OwnersDTO> implements OwnersService {

    @Override
    public Page<OwnersDTO> basePage(OwnersDTO ownersDTO) {
        if (null != ownersDTO.getCurrent() && null != ownersDTO.getPageSize())
            ownersDTO.setCurrent((ownersDTO.getCurrent() - 1) * ownersDTO.getPageSize());
        List<OwnersDTO> list = this.baseMapper.findList(ownersDTO);
        int count = this.baseMapper.findPageCount(ownersDTO);
        Page<OwnersDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<OwnersDTO> findList(OwnersDTO ownersDTO) {
        return this.baseMapper.findList(ownersDTO);
    }

}
