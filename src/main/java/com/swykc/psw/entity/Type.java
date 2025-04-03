package com.swykc.psw.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Entity
@Table(name = "psw_type")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
@EnableJpaAuditing
public class Type {

    @Id
    @Column(name = "type_id", nullable = false)
    private Long typeId;

    @Column(name = "type_name", nullable = false, unique = true)
    private String typeName;

    @Column(name = "type_feature", nullable = false, unique = true)
    private String typeFeature;

}
