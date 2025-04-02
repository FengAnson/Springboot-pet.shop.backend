package com.swykc.psw.handler;

import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.http.JsonResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CommonGlobalExceptionHandler {

    // 统一处理所有异常
    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public JsonResponse<String> commonExceptionHandler(Exception e) {
        String errorMsg = e.getMessage();
        if (e instanceof ConditionException) {
            String errorCode = ((ConditionException) e).getCode();
            return JsonResponse.error( errorCode,errorMsg); // 错误信息返回给前端
        } else {
            return JsonResponse.error("500 ", errorMsg); // 处理未知异常，返回500
        }
    }
}
