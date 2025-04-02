package com.swykc.psw.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "psw_role")
@EntityListeners(AuditingEntityListener.class)
@Data
public class Role {

    @Id
    @Column(name = "role_id", nullable = false)
    private Long id;

    @Column(name = "role", nullable = false, unique = true)
    private String role;

}
