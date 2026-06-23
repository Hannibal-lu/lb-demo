package com.example.demo.common;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * 【固定模板】全局异常处理 —— 面试加分项，两个 @ExceptionHandler 照搬即可
 *
 * 机试只需记住两个方法：
 *   1. handleValidation  → 拦截 @Valid 校验失败，返回 400 + 字段级错误信息
 *   2. handleException   → 兜底异常，返回 500
 */
@RestControllerAdvice  // 【重点】= @ControllerAdvice + @ResponseBody
public class GlobalExceptionHandler {

    // 【固定模板】参数校验失败 → 400，把每个字段的错误拼成字符串
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> handleValidation(MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldErrors()
                .stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return Result.fail(400, msg);
    }

    // 【固定模板】兜底异常 → 500
    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e) {
        return Result.fail(e.getMessage());
    }
}
