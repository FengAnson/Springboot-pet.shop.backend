package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.constant.S3Constants;
import com.swykc.psw.dto.Request.GoodRequest;
import com.swykc.psw.entity.Good;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.GoodRepository;
import com.swykc.psw.storage.S3Service;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GoodService {

    private final GoodRepository goodRepository;

    private final Snowflake snowflake;

    private final S3Service s3Service;

    public Good createGood(GoodRequest goodRequest) {
        Optional.ofNullable(goodRepository.findByGoodName(goodRequest.getGoodName()))
                .ifPresent(g -> { throw new ConditionException("当前商品已存在");});
        Good newGood = new Good();
        newGood.setGoodId(snowflake.nextId());
        newGood.setGoodName(goodRequest.getGoodName());
        newGood.setPrice(goodRequest.getPrice());
        newGood.setStock(goodRequest.getStock());
        newGood.setDescription(goodRequest.getDescription());
        newGood.setImage("");
        goodRepository.save(newGood);
        return newGood;
    }

    public Good updateGood(Long id, GoodRequest goodRequest) {
        Good dbGood = goodRepository.findById(id)
                .orElseThrow(() -> new ConditionException("商品不存在"));
        Optional.ofNullable(goodRepository.findByGoodName(goodRequest.getGoodName()))
                .ifPresent(g -> { throw new ConditionException("当前商品已存在");});
        dbGood.setGoodName(goodRequest.getGoodName());
        dbGood.setPrice(goodRequest.getPrice());
        dbGood.setStock(goodRequest.getStock());
        dbGood.setDescription(goodRequest.getDescription());
        goodRepository.save(dbGood);
        return dbGood;
    }

    @SneakyThrows
    public Good uploadGoodImage(Long id, MultipartFile file) {
        Optional.ofNullable(file)
                .filter(f -> !f.isEmpty())
                .orElseThrow(() -> new ConditionException("上传文件不能为空"));
        Good dbGood = goodRepository.findById(id)
                .orElseThrow(() -> new ConditionException("商品不存在"));
        dbGood.setImage(s3Service.uploadFile(file, S3Constants.GOODS_IMAGE_PATH));
        goodRepository.save(dbGood);
        return dbGood;
    }

}
