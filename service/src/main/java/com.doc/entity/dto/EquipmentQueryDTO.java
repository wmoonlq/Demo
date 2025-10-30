package com.doc.entity.dto;

import lombok.Data;

@Data
public class EquipmentQueryDTO {
    private String name; // 名称模糊查询
    private String category; // 分类精确查询
    private String inventoryStatus; // 库存状态精确查询
    private Integer pageNum = 1; // 页码，默认第1页
    private Integer pageSize = 10; // 每页条数，默认10条
}