package com.example.smart_ledger.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class User {
    private Integer id;
    private String username;
    private String password;
    private LocalDateTime createTime;
    private BigDecimal total_income;
    private BigDecimal total_expend;

    public User() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public BigDecimal getTotal_expend() {
        return total_expend;
    }

    public BigDecimal getTotal_income() {
        return total_income;
    }

    public void setTotal_expend(BigDecimal total_expend) {
        this.total_expend = total_expend;
    }

    public void setTotal_income(BigDecimal total_income) {
        this.total_income = total_income;
    }
}