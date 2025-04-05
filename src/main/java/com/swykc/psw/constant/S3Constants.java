package com.swykc.psw.constant;

public interface S3Constants {

    // 定义过期时间常量，单位：毫秒，1小时
    public static final long EXPIRATION_TIME = 60 * 60 * 1000; // 1小时 = 60分钟 * 60秒 * 1000毫秒

    //上传路径
    public static final String PETS_IMAGE_PATH = "PetsImage/";
    public static final String GOODS_IMAGE_PATH = "GoodsImage/";
    public static final String USERS_IMAGE_PATH = "UserAvatars/";
    public static final String FORUMS_IMAGE_PATH = "ForumsImage/";

}
