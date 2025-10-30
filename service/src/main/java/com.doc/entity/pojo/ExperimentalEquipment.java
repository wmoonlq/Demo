package com.doc.entity.pojo;

import lombok.Data;

@Data
public class ExperimentalEquipment {
    private Integer id; // 自增主键
    private String name; // 器材名称
    private String specification; // 基础规格
    private String inventoryStatus; // 库存状态（字符串类型）
    private Integer availableQuantity; // 可用数量
    private String category; // 分类
    private String borrowingRules; // 借用规则
    private String remarks; // 备注
}