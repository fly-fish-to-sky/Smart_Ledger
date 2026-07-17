package com.example.smart_ledger.mapper;

import com.example.smart_ledger.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

public interface UserMapper {
    @Insert("INSERT INTO `user`(username,password) VALUES (#{username},#{password})")
    @Options(useGeneratedKeys=true,keyProperty="id")
    void insertUser(User user);
    @Select("select id,username,password,create_time from user where username =#{username}")
    User selectByUsername(String username);
}
