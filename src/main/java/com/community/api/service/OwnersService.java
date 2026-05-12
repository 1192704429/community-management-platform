package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.OwnersDTO;
import java.util.List;
/**
* @description: 业主列表业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface OwnersService extends IService<OwnersDTO> {

    /**
    * 默认分页方法
    * @param ownersDTO
    * @return
    */
    Page<OwnersDTO> basePage(OwnersDTO ownersDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param ownersDTO
    * @return
    */
    List<OwnersDTO> findList(OwnersDTO ownersDTO);

}
