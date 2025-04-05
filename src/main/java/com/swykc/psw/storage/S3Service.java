package com.swykc.psw.storage;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.UUID;

@Log4j2
@Service
public class S3Service {

    @Autowired
    private AmazonS3 s3Client;

    @Value("${aws.s3.bucketName}")
    private String bucketName;

    @Value("${aws.r2.endpointUrl}")
    private String awsR2Url;

    @SneakyThrows
    public String uploadFile(MultipartFile file, String url) {
        // 获取文件的原始名称
        String originalFilename = file.getOriginalFilename();
        int index = originalFilename.lastIndexOf(".");
        String suffix = originalFilename.substring(index);
        String prefix = UUID.randomUUID().toString();  // 使用 UUID 确保唯一性
        String keyName = url + prefix + suffix;  // 最终的文件路径
        // 获取文件的 MIME 类型
        String fileType = file.getContentType();
        // 创建 S3 上传的元数据对象
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(fileType);
        // 设置 Content-Disposition 为 inline，使得图片能够在浏览器中预览
        metadata.setContentDisposition("inline; filename=\"" + keyName + "\"");
        // 上传文件到 S3
        s3Client.putObject(bucketName, keyName, file.getInputStream(), metadata);
        // 返回图片的正式URL
        return awsR2Url + keyName;
    }

    public String generateTemporaryUrlForFile(String fileUrl){
        String keyName = fileUrl.replace(awsR2Url, "");
        GeneratePresignedUrlRequest generatePresignedUrlRequest =
                new GeneratePresignedUrlRequest(bucketName, keyName)
                        .withExpiration(new Date(System.currentTimeMillis() + 60 * 60 * 1000)); // 过期时间

        // 返回临时的预签名URL
        return s3Client.generatePresignedUrl(generatePresignedUrlRequest).toString();
    }

}
