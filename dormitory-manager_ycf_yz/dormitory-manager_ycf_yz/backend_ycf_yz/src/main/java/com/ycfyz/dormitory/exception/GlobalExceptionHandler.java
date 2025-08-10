package com.ycfyz.dormitory.exception;

import com.ycfyz.dormitory.common.response.Result;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result handleException(Exception e_ycf_yz) {
        e_ycf_yz.printStackTrace();
        return Result.error(500, "服务器内部错误：" + e_ycf_yz.getMessage());
    }

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result handleBusinessException(BusinessException e_ycf_yz) {
        e_ycf_yz.printStackTrace();
        return Result.error(e_ycf_yz.getCode(), e_ycf_yz.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public Result handleAccessDeniedException(AccessDeniedException e_ycf_yz) {
        e_ycf_yz.printStackTrace();
        return Result.error(403, "没有权限访问该资源");
    }

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Result handleBadCredentialsException(BadCredentialsException e_ycf_yz) {
        e_ycf_yz.printStackTrace();
        return Result.error(401, "用户名或密码错误");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result handleMethodArgumentNotValidException(MethodArgumentNotValidException e_ycf_yz) {
        e_ycf_yz.printStackTrace();
        List<FieldError> fieldErrors_ycf_yz = e_ycf_yz.getBindingResult().getFieldErrors();
        String message_ycf_yz = fieldErrors_ycf_yz.stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return Result.error(400, "参数验证失败：" + message_ycf_yz);
    }

    @ExceptionHandler(BindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result handleBindException(BindException e_ycf_yz) {
        e_ycf_yz.printStackTrace();
        List<FieldError> fieldErrors_ycf_yz = e_ycf_yz.getBindingResult().getFieldErrors();
        String message_ycf_yz = fieldErrors_ycf_yz.stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return Result.error(400, "参数绑定失败：" + message_ycf_yz);
    }
}