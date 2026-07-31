package com.example.smart_ledger.common;

public class Result<T> {
    private Integer code;
    private String msg;
    private T data;


    public static <T>Result<T>success(T data,String msg){
        Result<T> result=new Result<>();
        result.setCode((200));
        result.setMsg(msg);
        result.setData(data);
        return result;
    }

    public static <T>Result<T>fail(String msg){
        Result<T>result=new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
