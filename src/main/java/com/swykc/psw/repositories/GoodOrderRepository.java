package com.swykc.psw.repositories;

import com.swykc.psw.entity.GoodOrder;
import com.swykc.psw.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodOrderRepository extends JpaRepository<GoodOrder, Long> {

    Page<GoodOrder> findByUser(User user, Pageable pageable);
}
