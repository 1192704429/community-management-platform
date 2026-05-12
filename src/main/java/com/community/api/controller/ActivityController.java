package com.community.api.controller;

import com.community.api.common.BaseController;
import com.community.api.common.ReturnMsg;
import com.community.api.dto.ActivityDTO;
import com.community.api.service.ActivityService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.community.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;
import java.util.Date;
/**
* @description: 活动列表对外接口层
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
@RestController
@RequestMapping("/activity")
public class ActivityController extends BaseController<ActivityService, ActivityDTO> {


    @Override
    @Resource(name = "activityService")
    protected void setBaseService(ActivityService activityService) {
        this.baseService = activityService;
    }

    /**
    * 默认分页查询
    * @param activityDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody ActivityDTO activityDTO) {
        return ReturnMsg.ok(baseService.basePage(activityDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param activityDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody ActivityDTO activityDTO) {
        return ReturnMsg.ok(baseService.findList(activityDTO));
    }

    @Override
    protected void beforeSave(ActivityDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

