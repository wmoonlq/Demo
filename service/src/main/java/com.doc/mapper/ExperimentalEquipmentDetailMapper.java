package com.doc.mapper;

import com.doc.entity.pojo.ExperimentalEquipmentDetail;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface ExperimentalEquipmentDetailMapper {

    @Delete("delete from experimental_equipment_detail where equipment_id=#{equipmentId}")
    int deleteByEquipmentId(@Param("equipmentId") Integer equipmentId);


}