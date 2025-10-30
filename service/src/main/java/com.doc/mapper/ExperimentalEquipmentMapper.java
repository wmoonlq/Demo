package com.doc.mapper;

import com.doc.entity.dto.EquipmentQueryDTO;
import com.doc.entity.pojo.ExperimentalEquipment;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ExperimentalEquipmentMapper {

    @Select("select * from experimental_equipment where id=#{id}")
    ExperimentalEquipment selectById(Integer id);

    /**
     * 查全部
     * @return
     * List<ExperimentalEquipment>
     */
    @Select("select * from experimental_equipment")
    List<ExperimentalEquipment> selectAll();

    /**
     *
     * @param id
     * @return
     * Integer
     */
    @Delete("delete from experimental_equipment where id=#{id}")
    Integer deleteOne(Integer id);
}