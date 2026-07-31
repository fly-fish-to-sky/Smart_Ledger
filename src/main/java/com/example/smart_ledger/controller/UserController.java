package com.example.smart_ledger.controller;

import com.example.smart_ledger.common.Result;
import com.example.smart_ledger.entity.User;
import com.example.smart_ledger.service.api.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.smart_ledger.common.Result;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/addUser")
    public Result<Void> addUser(String username, String password) {
        User addUser = new User();
        addUser.setUsername(username);
        addUser.setPassword(password);
        userService.addUser(addUser);
        return Result.success(null, "用户添加成功");
    }

    @GetMapping("/finduser")
    public Result<User> searchUser(String username) {
        User user = userService.searchUser(username);
        return Result.success(user, "查询成功");
    }

    @GetMapping("/login")
    public Result<Void> login(String username, String password) {
        userService.login(username, password);
        return Result.success(null, "登录成功");
    }

    @GetMapping("/delete")
    public Result<Void> deleteUser(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        userService.deleteUser(user);
        return Result.success(null, "删除成功");
    }

    @GetMapping("/updatePwd")
    public Result<Void> updatePassword(String username, String oldPwd, String newPwd) {
        userService.updatePassword(username, oldPwd, newPwd);
        return Result.success(null, "密码修改成功");
    }
}