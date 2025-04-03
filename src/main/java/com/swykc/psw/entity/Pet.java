package com.swykc.psw.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Entity
@Table(name = "psw_pet")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
@EnableJpaAuditing
public class Pet {

    @Id
    @Column(name = "pet_id", nullable = false)
    private Long petId;

    @Column(name = "pet_name", nullable = false, unique = true)
    private String petName;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "image", nullable = false)
    private String image;

    @Column(name = "color", nullable = false)
    private String color;

    @Column(name = "sex", nullable = false)
    private String sex;

    @Column(name = "weight", nullable = false)
    private String weight;

    @Column(name = "birth_date", nullable = false)
    private Long birthDate;

    @Column(name = "sale_status", nullable = false)
    private Boolean saleStatus;

    @ManyToOne
    @JoinColumn(name = "type_id", referencedColumnName = "type_id", nullable = false)
    private Type type;

}
