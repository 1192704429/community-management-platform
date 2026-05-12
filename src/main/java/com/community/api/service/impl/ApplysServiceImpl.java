package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.ApplysDao;
import com.community.api.dto.ApplysDTO;
import com.community.api.service.ApplysService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 申请表业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("applysService")
public class ApplysServiceImpl extends ServiceImpl<ApplysDao, ApplysDTO> implements ApplysService {

    @Override
    public Page<ApplysDTO> basePage(ApplysDTO applysDTO) {
        if (null != applysDTO.getCurrent() && null != applysDTO.getPageSize())
            applysDTO.setCurrent((applysDTO.getCurrent() - 1) * applysDTO.getPageSize());
        List<ApplysDTO> list = this.baseMapper.findList(applysDTO);
        int count = this.baseMapper.findPageCount(applysDTO);
        Page<ApplysDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<ApplysDTO> findList(ApplysDTO applysDTO) {
        return this.baseMapper.findList(applysDTO);
    }

}
