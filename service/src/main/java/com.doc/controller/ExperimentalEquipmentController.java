package com.doc.controller;

import com.doc.entity.dto.EquipmentQueryDTO;
import com.doc.entity.pojo.ExperimentalEquipment;
import com.doc.result.Result;
import com.doc.service.ExperimentalEquipmentService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipments")
@Slf4j
public class ExperimentalEquipmentController {

    @Autowired
    private ExperimentalEquipmentService equipmentService;

    /**
     * 根据ID查询单条器材
     * GET /api/equipments/{id}
     */
    @GetMapping("/{id}")
    public Result<ExperimentalEquipment> getById(@PathVariable Integer id) {
        ExperimentalEquipment equipment = equipmentService.getById(id);

        return Result.success(equipment);
    }

    /**
     * 查询所有器材（无分页，建议仅用于数据量小时）
     * GET /api/equipments/all
     */
    @GetMapping("/all")
    public Result<List<ExperimentalEquipment>> getAll() {
        List<ExperimentalEquipment> list = equipmentService.getAll();
        return Result.success(list);
    }

    @DeleteMapping("/{id}")
    public Result deleteOne(@PathVariable Integer id) throws Exception {
        log.info("删除的id为{}", id);
        equipmentService.deleteOne(id);
        return Result.success();
    }

}