package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.OpinionsDao;
import com.community.api.dto.OpinionsDTO;
import com.community.api.service.OpinionsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 意见表业务层实现类
* @author: wuming
* @create: 2023.05.19 13:49:29
*/
@Service("opinionsService")
public class OpinionsServiceImpl extends ServiceImpl<OpinionsDao, OpinionsDTO> implements OpinionsService {

    @Override
    public Page<OpinionsDTO> basePage(OpinionsDTO opinionsDTO) {
        if (null != opinionsDTO.getCurrent() && null != opinionsDTO.getPageSize())
            opinionsDTO.setCurrent((opinionsDTO.getCurrent() - 1) * opinionsDTO.getPageSize());
        List<OpinionsDTO> list = this.baseMapper.findList(opinionsDTO);
        int count = this.baseMapper.findPageCount(opinionsDTO);
        Page<OpinionsDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<OpinionsDTO> findList(OpinionsDTO opinionsDTO) {
        return this.baseMapper.findList(opinionsDTO);
    }

}
