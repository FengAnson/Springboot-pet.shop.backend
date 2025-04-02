package com.swykc.psw.exception;

import lombok.Getter;

import java.io.Serial;

/**
 * 自定义异常类
 */
@Getter
public class ConditionException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String code;

    /**
     * 指定错误码和错误信息
     */
    public ConditionException(String code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 默认错误码 500
     */
    public ConditionException(String message) {
        super(message);
        this.code = "500";
    }

    /**
     * 允许传递异常原因
     */
    public ConditionException(String code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }

    public ConditionException(String message, Throwable cause) {
        super(message, cause);
        this.code = "500";
    }
}
