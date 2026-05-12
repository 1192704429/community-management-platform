package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.OnwerHouseDTO;
import java.util.List;
/**
* @description: 出租房源业务层接口
* @author: wuming
* @create: 2023.05.19 09:44:13
*/
public interface OnwerHouseService extends IService<OnwerHouseDTO> {

    /**
    * 默认分页方法
    * @param onwerHouseDTO
    * @return
    */
    Page<OnwerHouseDTO> basePage(OnwerHouseDTO onwerHouseDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param onwerHouseDTO
    * @return
    */
    List<OnwerHouseDTO> findList(OnwerHouseDTO onwerHouseDTO);

}
