package com.example.dpm.common;

/**
 * 业务异常：用于表达可预期的业务错误，由全局异常处理器统一转换为 Result 响应
 */
public class BusinessException extends RuntimeException {

    private final int code;

    public BusinessException(String message) {
        this(400, message);
    }

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
