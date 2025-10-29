package com.doc.mapper;

import com.doc.entity.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("select id ,name,password,role from user where name=#{username}")
    User queryOne(String username);
}
