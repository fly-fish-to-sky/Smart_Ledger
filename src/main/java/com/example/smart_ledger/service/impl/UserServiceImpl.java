package com.example.smart_ledger.service.impl;

import com.example.smart_ledger.entity.User;
import com.example.smart_ledger.mapper.UserMapper;
import com.example.smart_ledger.service.api.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public void addUser(User user) {
        String username=user.getUsername();
        if(!username.matches("^[0-9]+$")||username.length()!=8){
            throw new RuntimeException("账号要求只能填写数字，并且只能是8位");
        }
        if(userMapper.selectByUsername(username)!=null){
            throw new RuntimeException("该账号已存在");
        }
        String password=user.getPassword();
        if(password.length()<6){
            throw new RuntimeException("密码不能小于6位");
        }
        userMapper.insertUser(user);
    }

    @Override
    public User searchUser(String username) {
        User user=userMapper.selectByUsername(username);
        if(user==null){
            throw new RuntimeException("未查询到该用户");
        }
        return user;
    }

    @Override
    public User login(String username,String password){
        User user=userMapper.selectByUsername(username);
        if(user==null){
            return null;
        }
        if(!user.getPassword().equals(password)){
            return null;
        }
        return user;
    }

    @Override
    public void deleteUser(User user){
        String username=user.getUsername();
        User deleteuser=userMapper.selectByUsername(username);
        if(deleteuser==null){
            throw new RuntimeException("没有该账户");
        }
        String password=user.getPassword();
        if(!password.equals(deleteuser.getPassword())){
            throw new RuntimeException("密码错误");
        }
        userMapper.deleteByUsername(username);
    }

    @Override
    public void updatePassword(String username,String oldPwd,String newPwd){
        User user=userMapper.selectByUsername(username);
        if(user==null){
            throw new RuntimeException("未查询到该账户");
        }
        if(!oldPwd.equals(user.getPassword())){
            throw new RuntimeException("密码错误");
        }
        if(newPwd.length()<6){
            throw new RuntimeException("密码不能小于6位");
        }
        userMapper.updatePwd(username,newPwd);
    }
}