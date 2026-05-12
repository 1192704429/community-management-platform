package com.community.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.community.api.dao.ActivityDao;
import com.community.api.dto.ActivityDTO;
import com.community.api.service.ActivityService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 活动列表业务层实现类
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@Service("activityService")
public class ActivityServiceImpl extends ServiceImpl<ActivityDao, ActivityDTO> implements ActivityService {

    @Override
    public Page<ActivityDTO> basePage(ActivityDTO activityDTO) {
        if (null != activityDTO.getCurrent() && null != activityDTO.getPageSize())
            activityDTO.setCurrent((activityDTO.getCurrent() - 1) * activityDTO.getPageSize());
        List<ActivityDTO> list = this.baseMapper.findList(activityDTO);
        int count = this.baseMapper.findPageCount(activityDTO);
        Page<ActivityDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<ActivityDTO> findList(ActivityDTO activityDTO) {
        return this.baseMapper.findList(activityDTO);
    }

}
