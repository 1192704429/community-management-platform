package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.ManagesDao;
import com.community.api.dto.ManagesDTO;
import com.community.api.service.ManagesService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 管理员列表业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("managesService")
public class ManagesServiceImpl extends ServiceImpl<ManagesDao, ManagesDTO> implements ManagesService {

    @Override
    public Page<ManagesDTO> basePage(ManagesDTO managesDTO) {
        if (null != managesDTO.getCurrent() && null != managesDTO.getPageSize())
            managesDTO.setCurrent((managesDTO.getCurrent() - 1) * managesDTO.getPageSize());
        List<ManagesDTO> list = this.baseMapper.findList(managesDTO);
        int count = this.baseMapper.findPageCount(managesDTO);
        Page<ManagesDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<ManagesDTO> findList(ManagesDTO managesDTO) {
        return this.baseMapper.findList(managesDTO);
    }

}
