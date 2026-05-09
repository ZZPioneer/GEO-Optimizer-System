package com.example.geooptimizesystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.geooptimizesystem.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT * FROM geo_users WHERE username = #{username} AND status = 1")
    User selectByUsername(String username);

    @Select("SELECT * FROM geo_users WHERE email = #{email}")
    User selectByEmail(String email);
}
