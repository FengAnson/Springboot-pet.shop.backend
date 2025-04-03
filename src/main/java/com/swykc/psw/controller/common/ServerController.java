package com.swykc.psw.controller.common;

import com.swykc.psw.http.JsonResponse;
import com.swykc.psw.util.RSAUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/key")
@RequiredArgsConstructor
public class ServerController {

    /**
     * RSA公钥
     */
    @GetMapping("/rsaPublicKey")
    public JsonResponse<String> getRsaPublicKey() {
        String rsaPublicKey = RSAUtil.getPublicKeyStr();
        return JsonResponse.success(rsaPublicKey);
    }
}