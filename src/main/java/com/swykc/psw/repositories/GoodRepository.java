package com.swykc.psw.repositories;

import com.swykc.psw.dto.GoodRequest;
import com.swykc.psw.entity.Good;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodRepository extends JpaRepository<Good, Long>, JpaSpecificationExecutor<Good> {

    Good findByGoodName(String goodName);
}