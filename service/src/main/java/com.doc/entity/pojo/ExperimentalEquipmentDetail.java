package com.doc.entity.pojo;

import lombok.Data;

@Data // Lombok 注解：自动生成 getter、setter、toString、equals、hashCode 方法
public class ExperimentalEquipmentDetail {

    /**
     * 详情记录ID（自增主键）
     */
    private Integer id;

    /**
     * 逻辑关联主表器材ID（需在应用层确保对应主表id存在）
     * 数据库层面有唯一约束，避免重复关联
     */
    private Integer equipmentId;

    /**
     * 详细规格参数（比主表更详实的技术指标）
     */
    private String specification;

    /**
     * 器材品牌（如赛多利斯、湘仪等）
     */
    private String brand;

    /**
     * 详细说明（用途、操作要点、注意事项等，支持长文本）
     */
    private String description;

    /**
     * 图片路径/URL（存储服务器本地路径或云存储地址）
     */
    private String imageUrl;
}