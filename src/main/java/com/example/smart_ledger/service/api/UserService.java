package com.example.smart_ledger.service.api;

import com.example.smart_ledger.entity.User;

public interface UserService {
    void addUser(User user);
    User searchUser(String username);
    User login(String username,String password);
    void deleteUser(User user);
    void updatePassword(String username,String oldPwd,String newPwd);
}
