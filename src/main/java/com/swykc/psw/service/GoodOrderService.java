package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.dto.Request.GoodOrderRequest;
import com.swykc.psw.entity.Good;
import com.swykc.psw.entity.GoodOrder;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.GoodOrderRepository;
import com.swykc.psw.repositories.GoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GoodOrderService {

    private final GoodRepository goodRepository;

    private final GoodOrderRepository goodOrderRepository;

    private final UserSupport userSupport;

    private final Snowflake snowflake;

    public GoodOrder createGoodOrder(Long id, GoodOrderRequest goodOrderRequest) {
        Good dbGood = goodRepository.findById(id)
                .orElseThrow(() -> new ConditionException("物品不存在"));
        Optional.of(dbGood.getStock() - goodOrderRequest.getNumber())
                .filter(stock -> stock >= 0)
                .orElseThrow(() -> new ConditionException("库存不足"));
        dbGood.setStock(dbGood.getStock() - goodOrderRequest.getNumber());
        goodRepository.save(dbGood);
        GoodOrder newGoodOrder = new GoodOrder();
        newGoodOrder.setGoodOrderId(snowflake.nextId());
        newGoodOrder.setUser(userSupport.getCurrentUser());
        newGoodOrder.setGood(dbGood);
        newGoodOrder.setTotalPrice(dbGood.getPrice().multiply(BigDecimal.valueOf(goodOrderRequest.getNumber())));
        newGoodOrder.setCount(goodOrderRequest.getNumber());
        newGoodOrder.setShippingStatus(false);
        goodOrderRepository.save(newGoodOrder);
        return goodOrderRepository.findById(newGoodOrder.getGoodOrderId())
                .orElseThrow(() -> new ConditionException("订单不存在"));
    }

    public void deleteGoodOrder(Long id) {
        GoodOrder dbGoodOrder = goodOrderRepository.findById(id)
                .orElseThrow(() -> new ConditionException("订单不存在"));
        Good dbGood = dbGoodOrder.getGood();
        dbGood.setStock(dbGood.getStock() + dbGoodOrder.getCount());
        goodRepository.save(dbGood);
        goodOrderRepository.deleteById(id);
    }
}
