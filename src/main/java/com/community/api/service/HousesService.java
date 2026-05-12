package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.HousesDTO;
import java.util.List;
/**
* @description: 房源信息业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface HousesService extends IService<HousesDTO> {

    /**
    * 默认分页方法
    * @param housesDTO
    * @return
    */
    Page<HousesDTO> basePage(HousesDTO housesDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param housesDTO
    * @return
    */
    List<HousesDTO> findList(HousesDTO housesDTO);

}
