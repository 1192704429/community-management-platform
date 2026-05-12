package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.OpinionsDTO;
import java.util.List;
/**
* @description: 意见表业务层接口
* @author: wuming
* @create: 2023.05.19 13:49:29
*/
public interface OpinionsService extends IService<OpinionsDTO> {

    /**
    * 默认分页方法
    * @param opinionsDTO
    * @return
    */
    Page<OpinionsDTO> basePage(OpinionsDTO opinionsDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param opinionsDTO
    * @return
    */
    List<OpinionsDTO> findList(OpinionsDTO opinionsDTO);

}
