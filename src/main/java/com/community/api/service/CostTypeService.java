package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.CostTypeDTO;
import java.util.List;
/**
* @description: 费用类型业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface CostTypeService extends IService<CostTypeDTO> {

    /**
    * 默认分页方法
    * @param costTypeDTO
    * @return
    */
    Page<CostTypeDTO> basePage(CostTypeDTO costTypeDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param costTypeDTO
    * @return
    */
    List<CostTypeDTO> findList(CostTypeDTO costTypeDTO);

}
