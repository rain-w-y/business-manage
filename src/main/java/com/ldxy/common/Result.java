package com.ldxy.common;

import com.ldxy.enums.ResultCode;
import lombok.Data;

import java.io.Serializable;

@Data
public class Result<T>  implements Serializable {
    private int code;       // 状态码
    private String msg;     // 消息
    private T data;         // 数据体
    // 成功响应（无数据，无信息）
    public static <T> Result<T> success() {
        return success(ResultCode.SUCCESS.getMsg());
    }
    // 成功响应（无数据,有信息）
    public static <T> Result<T> success(String msg) {
        Result<T> result = new Result<>();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMsg(msg);
        return result;
    }
    // 成功响应（有数据，无信息）
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMsg(ResultCode.SUCCESS.getMsg());
        result.setData(data);
        return result;
    }
    // 成功响应（有数据，有信息）
    public static <T> Result<T> success(String msg,T data) {
        Result<T> result = new Result<>();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMsg(msg);
        result.setData(data);
        return result;
    }
    // 失败响应
    public static <T> Result<T> fail() {
        Result<T> result = new Result<>();
        result.setCode(ResultCode.FAILED.getCode());
        result.setMsg(ResultCode.FAILED.getMsg());
        return result;
    }
    public static <T> Result<T> fail(String msg) {
        Result<T> result = new Result<>();
        result.setCode(ResultCode.FAILED.getCode());
        result.setMsg(msg);
        return result;
    }
    public static <T> Result<T> fail(int code,String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
    public static <T> Result<T> fail(int code,String msg,T data) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }
    // 参数校验失败
    public static <T> Result<T> validateFailed(String msg) {
        return fail(ResultCode.VALIDATE_FAILED.getCode(), msg);
    }
    public static <T> Result<T> validateFailed(String msg, T data) {
        return fail(ResultCode.VALIDATE_FAILED.getCode(), msg,data);
    }

}
