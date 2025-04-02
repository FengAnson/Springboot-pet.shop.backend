package com.swykc.psw.http;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一 JSON 返回结构
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JsonResponse<T> {

    private String code; // 状态码 (0=成功, 其他=失败)
    private String message;  // 提示信息
    private T data;      // 返回数据

    /**
     * 成功（无数据）
     */
    public static <T> JsonResponse<T> success() {
        return new JsonResponse<>("0", "成功", null);
    }

    /**
     * 成功（带数据）
     */
    public static <T> JsonResponse<T> success(T data) {
        return new JsonResponse<>("0", "成功", data);
    }

    /**
     * 失败（默认错误码 1）
     */
    public static <T> JsonResponse<T> error() {
        return new JsonResponse<>("1", "失败", null);
    }

    /**
     * 失败（自定义错误信息）
     */
    public static <T> JsonResponse<T> error(String code, String msg) {
        return new JsonResponse<>(code, msg, null);
    }
}
