package com.doc.service.Impl;

import cn.hutool.db.PageResult;
import com.doc.entity.dto.EquipmentQueryDTO;
import com.doc.entity.pojo.ExperimentalEquipment;
import com.doc.mapper.ExperimentalEquipmentDetailMapper;
import com.doc.mapper.ExperimentalEquipmentMapper;
import com.doc.service.ExperimentalEquipmentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// 服务层实现类：实现接口定义的方法，处理具体业务逻辑
@Service
@Slf4j

public class ExperimentalEquipmentServiceImpl implements ExperimentalEquipmentService {


    @Autowired
    private ExperimentalEquipmentMapper equipmentMapper;
    @Autowired
    private ExperimentalEquipmentDetailMapper equipmentDetailMapper;

    @Override
    public ExperimentalEquipment getById(Integer id) {
        if (id == null) {
            return null; // 入参校验：ID为空时返回null
        }
        return equipmentMapper.selectById(id); // 调用Mapper查询
    }

    @Override
    public List<ExperimentalEquipment> getAll() {
        return equipmentMapper.selectAll(); // 调用Mapper查询所有数据
    }

    @Override
    @Transactional
    public Integer deleteOne(Integer id) throws Exception {

        int i = equipmentDetailMapper.deleteByEquipmentId(id);
        if (i < 0){
            throw new Exception("删除失败");
        }
        return equipmentMapper.deleteOne(id);
    }

}