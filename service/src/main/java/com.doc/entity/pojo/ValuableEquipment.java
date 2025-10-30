package com.doc.entity.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 贵重实验器材实体类
 * 使用Lombok简化代码
 */
@Data
public class ValuableEquipment implements Serializable {

    private Integer id;
    private String assetNumber;
    private String name;
    private String price;
    private String images;
    private String usageInstruction;
    private String precautions;
}