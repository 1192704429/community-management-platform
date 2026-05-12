package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.ManagesDTO;
import java.util.List;
/**
* @description: 管理员列表业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface ManagesService extends IService<ManagesDTO> {

    /**
    * 默认分页方法
    * @param managesDTO
    * @return
    */
    Page<ManagesDTO> basePage(ManagesDTO managesDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param managesDTO
    * @return
    */
    List<ManagesDTO> findList(ManagesDTO managesDTO);

}
