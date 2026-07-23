package com.example.smart_ledger.controller;

import com.example.smart_ledger.entity.User;
import com.example.smart_ledger.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/user")

public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }

    @GetMapping("/addUser")
    public String addUser(String username,String password){
        User addUser=new User();
        addUser.setUsername(username);
        addUser.setPassword(password);
        try{
            userService.addUser(addUser);
            return "用户添加成功，id为"+addUser.getId();
        }
        catch(RuntimeException e){
            return e.getMessage();
        }
    }

    @GetMapping("/finduser")
    public String searchUser(String username){
        User user =userService.searchUser(username);
        if(user==null){
            return "未查询到该用户";
        }
        return "查询成功，用户账号:"+user.getUsername()+",用户id:"+user.getId()+"用户姓名";
    }

    @GetMapping("/login")
    public String login(String username,String password){
        User user=userService.login(username,password);
        if(user==null){
            return "密码或者账号错误";
        }
        return "ok";
    }

    @GetMapping("/delete")
    public String deleteUser(String username,String password){
        User user=new User();
        user.setUsername(username);
        user.setPassword(password);
        try{
            userService.deleteUser(user);
            return "删除成功";
        }
        catch(RuntimeException e){
            return e.getMessage();
        }
    }

    @GetMapping("/updatePwd")
    public String updatePassword(String username,String oldPwd,String newPwd){
        try{
            userService.updatePassword(username,oldPwd,newPwd);
            return "密码修改成功";
        }
        catch (RuntimeException e){
            return e.getMessage();
        }
    }
}
