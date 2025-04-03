package com.swykc.psw.repositories;

import com.swykc.psw.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    UserDetails findByUsername(String username);

    @Query("select u from User u where u.username = :username ")
    User findByUserName(String username);

}
