package com.example.student.common.handler;

import com.example.student.common.model.ResponseResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 全局异常处理器
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 处理所有未捕获的异常
     * @param request 请求信息
     * @param e 异常对象
     * @return 响应结果
     */
    @ExceptionHandler(Exception.class)
    public ResponseResult<?> handleException(HttpServletRequest request, Exception e) {
        log.error("请求路径: {}", request.getRequestURI(), e);
        return ResponseResult.fail("系统内部错误");
    }

    /**
     * 处理 404 异常
     * @param request 请求信息
     * @param e 异常对象
     * @return 响应结果
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseResult<?> handleNoHandlerFoundException(HttpServletRequest request, NoHandlerFoundException e) {
        log.error("请求路径: {} 不存在", request.getRequestURI(), e);
        return ResponseResult.notFound();
    }

    /**
     * 处理 IllegalArgumentException 异常
     * @param request 请求信息
     * @param e 异常对象
     * @return 响应结果
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseResult<?> handleIllegalArgumentException(HttpServletRequest request, IllegalArgumentException e) {
        log.error("请求路径: {} 参数错误", request.getRequestURI(), e);
        return ResponseResult.fail(e.getMessage());
    }

    /**
     * 处理 NullPointerException 异常
     * @param request 请求信息
     * @param e 异常对象
     * @return 响应结果
     */
    @ExceptionHandler(NullPointerException.class)
    public ResponseResult<?> handleNullPointerException(HttpServletRequest request, NullPointerException e) {
        log.error("请求路径: {} 空指针异常", request.getRequestURI(), e);
        return ResponseResult.fail("系统内部错误");
    }
}
