package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.ApplysDTO;
import java.util.List;
/**
* @description: 申请表业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface ApplysService extends IService<ApplysDTO> {

    /**
    * 默认分页方法
    * @param applysDTO
    * @return
    */
    Page<ApplysDTO> basePage(ApplysDTO applysDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param applysDTO
    * @return
    */
    List<ApplysDTO> findList(ApplysDTO applysDTO);

}
