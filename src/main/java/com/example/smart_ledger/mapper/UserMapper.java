package com.example.smart_ledger.mapper;

import com.example.smart_ledger.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    @Insert("INSERT INTO `user` (username,password) VALUES(#{username},#{password})")
    @Options(useGeneratedKeys = true,keyProperty = "id")
    int insertUser(User user);

    @Select("select id,username,password,create_time from user where username =#{username}")
    User selectByUsername(String username);

    @Delete("DELETE FROM `user` WHERE username=#{username}")
    void deleteByUsername(String username);

    @Update("UPDATE `user` SET password=#{newPwd} WHERE username=#{username}")
    void updatePwd(@Param("username") String username,@Param("newPwd") String newPwd);
    @Select("select id,username,password,create_time from user where id =#{id}")
    User selectById(Integer id);
}
