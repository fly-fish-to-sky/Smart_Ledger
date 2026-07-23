package com.example.smart_ledger.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private Integer id;
    private Integer userId;
    private BigDecimal amount;
    private String type;
    private LocalDateTime createTime;
    private String payer;
    private String receiver;
    private String username;

    // 无参构造（MyBatis必须）
    public Transaction() {

    }
    public String getUsername(){
        return  username;
    }

    public void setUsername(String username){
        this.username=username;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public void setPayer(String payer){
        this.payer=payer;
    }

    public String getPayer(){
        return payer;
    }

    public void setReceiver(String receiver){
        this.receiver=receiver;
    }

    @Override
    public String toString() {
        return "Transaction{<br>" +
                "  id=" + id + "<br>" +
                "  userId=" + userId + "<br>" +
                "  amount=" + amount + "<br>" +
                "  type='" + type + '\'' + "<br>" +
                "  payer='" + payer + '\'' + "<br>" +
                "  receiver='" + receiver + '\'' + "<br>" +
                "  createTime=" + createTime + "<br>" +
                '}';
    }

    public String getReceiver(){
        return receiver;
    }
}