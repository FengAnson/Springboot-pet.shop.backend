package com.swykc.psw.storage;

import org.springframework.web.multipart.MultipartFile;

public interface S3Service {

    /**
     * 上传文件并返回文件的 URL
     */
    String uploadFile(MultipartFile file, String url) throws Exception;

    /**
     * 根据文件 URL 生成临时文件的 URL
     */
    String generateTemporaryUrlForFile(String fileUrl) ;
}
