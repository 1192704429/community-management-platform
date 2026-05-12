package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.ActivityDTO;
import java.util.List;
/**
* @description: 活动列表业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface ActivityService extends IService<ActivityDTO> {

    /**
    * 默认分页方法
    * @param activityDTO
    * @return
    */
    Page<ActivityDTO> basePage(ActivityDTO activityDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param activityDTO
    * @return
    */
    List<ActivityDTO> findList(ActivityDTO activityDTO);

}
