package com.swykc.psw.repositories;

import com.swykc.psw.entity.PetOrder;
import com.swykc.psw.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetOrderRepository extends JpaRepository<PetOrder, Long> {

    Page<PetOrder> findByUser(User currentUser, Pageable pageable);

}
