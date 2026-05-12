package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.ApplyTypeDTO;
import java.util.List;
/**
* @description: 维修类型业务层接口
* @author: wuming
* @create: 2023.05.19 10:06:04
*/
public interface ApplyTypeService extends IService<ApplyTypeDTO> {

    /**
    * 默认分页方法
    * @param applyTypeDTO
    * @return
    */
    Page<ApplyTypeDTO> basePage(ApplyTypeDTO applyTypeDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param applyTypeDTO
    * @return
    */
    List<ApplyTypeDTO> findList(ApplyTypeDTO applyTypeDTO);

}
