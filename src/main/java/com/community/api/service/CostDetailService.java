package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.CostDetailDTO;
import java.util.List;
/**
* @description: 缴费详情业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface CostDetailService extends IService<CostDetailDTO> {

    /**
    * 默认分页方法
    * @param costDetailDTO
    * @return
    */
    Page<CostDetailDTO> basePage(CostDetailDTO costDetailDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param costDetailDTO
    * @return
    */
    List<CostDetailDTO> findList(CostDetailDTO costDetailDTO);

}
