package com.ldxy.exception;

import com.ldxy.common.Result;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        e.printStackTrace();
        return Result.fail(e.getMessage());
    }
    @ExceptionHandler(IOException.class)
    public Result handleException(IOException e) {
        return Result.fail("数据传输出现错误");
    }
    @ExceptionHandler(FileUplodExcepion.class)
    public Result handleException(FileUplodExcepion e) {
        return Result.fail(e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result handleValidException(MethodArgumentNotValidException e) {
        BindingResult result = e.getBindingResult();
        Map<String ,Object> msg=new HashMap<>();
            result.getFieldErrors().forEach((ex)->{
                msg.put(ex.getField(),ex.getDefaultMessage());
            });
            return Result.validateFailed("校验失败",msg);
    }
}