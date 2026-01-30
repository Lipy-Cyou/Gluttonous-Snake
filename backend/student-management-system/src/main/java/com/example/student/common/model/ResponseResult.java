package com.example.student.common.model;

/**
 * 统一响应结果类
 */
public class ResponseResult<T> {
    /**
     * 响应码
     */
    private int code;
    /**
     * 响应消息
     */
    private String message;
    /**
     * 响应数据
     */
    private T data;

    // 构造器
    public ResponseResult() {
    }

    public ResponseResult(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 成功响应
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<T>(200, "成功", data);
    }

    /**
     * 成功响应
     * @param message 响应消息
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> ResponseResult<T> success(String message, T data) {
        return new ResponseResult<T>(200, message, data);
    }

    /**
     * 失败响应
     * @param code 响应码
     * @param message 响应消息
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> ResponseResult<T> fail(int code, String message) {
        return new ResponseResult<T>(code, message, null);
    }

    /**
     * 失败响应
     * @param message 响应消息
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> ResponseResult<T> fail(String message) {
        return new ResponseResult<T>(500, message, null);
    }

    /**
     * 未授权响应
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> ResponseResult<T> unauthorized() {
        return new ResponseResult<T>(401, "未授权", null);
    }

    /**
     * 禁止访问响应
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> ResponseResult<T> forbidden() {
        return new ResponseResult<T>(403, "禁止访问", null);
    }

    /**
     * 资源不存在响应
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> ResponseResult<T> notFound() {
        return new ResponseResult<T>(404, "资源不存在", null);
    }

    // Getter and Setter methods
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
