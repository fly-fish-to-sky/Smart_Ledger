package com.example.smart_ledger.dto.Transaction;

public class UpdateTransactionRequest {
    private String type;
    private Integer transId;
    private String username;
    private String password;

    public UpdateTransactionRequest(){}

    public String getType(){
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getTransId(){
        return  transId;
    }

    public void setTransId(Integer transId) {
        this.transId = transId;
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
}
