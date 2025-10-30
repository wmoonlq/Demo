package com.doc.service;

import com.doc.entity.dto.EquipmentQueryDTO;
import com.doc.entity.pojo.ExperimentalEquipment;

import java.util.List;

// 服务层接口：定义查询相关的契约方法
public interface ExperimentalEquipmentService {


    ExperimentalEquipment getById(Integer id);

    /**
     * 查询所有器材（无分页，适合数据量较小时）
     * @return 所有器材的列表
     */
    List<ExperimentalEquipment> getAll();


    Integer deleteOne(Integer id) throws Exception;
}