package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.CostRecordsDTO;
import java.util.List;
/**
* @description: 缴费记录业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface CostRecordsService extends IService<CostRecordsDTO> {

    /**
    * 默认分页方法
    * @param costRecordsDTO
    * @return
    */
    Page<CostRecordsDTO> basePage(CostRecordsDTO costRecordsDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param costRecordsDTO
    * @return
    */
    List<CostRecordsDTO> findList(CostRecordsDTO costRecordsDTO);

}
