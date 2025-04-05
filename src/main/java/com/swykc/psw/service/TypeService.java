package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.dto.Request.TypeRequest;
import com.swykc.psw.entity.Type;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.TypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TypeService {

    private final TypeRepository typeRepository;

    private final Snowflake snowflake;

    public Type createType(TypeRequest typeRequest) {
        Optional.ofNullable(typeRepository.findByTypeName(typeRequest.getTypeName()))
                .ifPresent(t -> { throw new ConditionException("当前类型已存在");});

        Type newtype = new Type();
        newtype.setTypeId(snowflake.nextId());
        newtype.setTypeName(typeRequest.getTypeName());
        newtype.setTypeFeature(typeRequest.getTypeFeature());
        typeRepository.save(newtype);
        return newtype;
    }

    public Type updateType(Long id, TypeRequest typeRequest) {
        Type dbType = typeRepository.findById(id)
                .orElseThrow(() -> new ConditionException("类型不存在"));
        Optional.ofNullable(typeRepository.findByTypeName(typeRequest.getTypeName()))
                .ifPresent(t -> { throw new ConditionException("当前账户已存在");});
        dbType.setTypeName(typeRequest.getTypeName());
        dbType.setTypeFeature(typeRequest.getTypeFeature());
        typeRepository.save(dbType);
        return dbType;
    }

}
