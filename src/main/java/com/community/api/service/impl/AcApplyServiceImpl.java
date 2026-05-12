package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.AcApplyDao;
import com.community.api.dto.AcApplyDTO;
import com.community.api.service.AcApplyService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 活动申请列表业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("acApplyService")
public class AcApplyServiceImpl extends ServiceImpl<AcApplyDao, AcApplyDTO> implements AcApplyService {

    @Override
    public Page<AcApplyDTO> basePage(AcApplyDTO acApplyDTO) {
        if (null != acApplyDTO.getCurrent() && null != acApplyDTO.getPageSize())
            acApplyDTO.setCurrent((acApplyDTO.getCurrent() - 1) * acApplyDTO.getPageSize());
        List<AcApplyDTO> list = this.baseMapper.findList(acApplyDTO);
        int count = this.baseMapper.findPageCount(acApplyDTO);
        Page<AcApplyDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<AcApplyDTO> findList(AcApplyDTO acApplyDTO) {
        return this.baseMapper.findList(acApplyDTO);
    }

}
