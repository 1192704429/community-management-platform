package com.community.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.community.api.dto.AcApplyDTO;
import java.util.List;
/**
* @description: 活动申请列表业务层接口
* @author: wuming
* @create: 2023.04.10 10:26:59
*/
public interface AcApplyService extends IService<AcApplyDTO> {

    /**
    * 默认分页方法
    * @param acApplyDTO
    * @return
    */
    Page<AcApplyDTO> basePage(AcApplyDTO acApplyDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param acApplyDTO
    * @return
    */
    List<AcApplyDTO> findList(AcApplyDTO acApplyDTO);

}
