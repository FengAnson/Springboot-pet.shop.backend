package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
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

    public Type createType(Type type) {
        Optional.ofNullable(typeRepository.findByTypeName(type.getTypeName()))
                .ifPresent(t -> { throw new ConditionException("当前类型已存在");});

        Type newtype = new Type();
        newtype.setTypeId(snowflake.nextId());
        newtype.setTypeName(type.getTypeName());
        newtype.setTypeFeature(type.getTypeFeature());
        typeRepository.save(newtype);
        return newtype;
    }

    public Type updateType(Long id, Type type) {
        Type dbType = typeRepository.findById(id)
                .orElseThrow(() -> new ConditionException("类型不存在"));
        Optional.ofNullable(typeRepository.findByTypeName(type.getTypeName()))
                .ifPresent(t -> { throw new ConditionException("当前账户已存在");});
        dbType.setTypeName(type.getTypeName());
        dbType.setTypeFeature(type.getTypeFeature());
        typeRepository.save(dbType);
        return dbType;
    }


}
