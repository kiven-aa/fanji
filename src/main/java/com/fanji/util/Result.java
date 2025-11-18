package com.fanji.util;

import lombok.Data;

/**
 * 统一返回结果
 * @param <T> 响应数据类型
 */
@Data
public class Result<T> {
    private int code;       // 响应码（200=成功，500=失败，400=参数错误）
    private String msg;     // 响应信息
    private T data;         // 响应数据

    public Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 成功响应（无数据）
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 成功响应（有数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 失败响应
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg, null);
    }

    // 登录失败响应
    public static <T> Result<T> loginError(String msg) {
        return new Result<>(401, msg, null);
    }

    // 参数错误响应
    public static <T> Result<T> badRequest(String msg) {
        return new Result<>(400, msg, null);
    }
}
