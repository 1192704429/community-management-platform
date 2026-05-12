package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.StallDTO;
import java.util.List;
/**
* @description: 车位详情业务层接口
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
public interface StallService extends IService<StallDTO> {

    /**
    * 默认分页方法
    * @param stallDTO
    * @return
    */
    Page<StallDTO> basePage(StallDTO stallDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param stallDTO
    * @return
    */
    List<StallDTO> findList(StallDTO stallDTO);

}
