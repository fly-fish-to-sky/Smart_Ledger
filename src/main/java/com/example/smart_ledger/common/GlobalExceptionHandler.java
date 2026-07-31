package com.example.smart_ledger.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public Result handleRuntimeExpection(RuntimeException e){
        return  Result.fail(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Result handleAllExpection(Exception e){
        e.printStackTrace();
        return Result.fail("服务器未知异常");
    }
}
