package com.swykc.psw.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;

@Entity
@Table(name = "psw_good")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
public class Good {

    @Id
    @Column(name = "good_id", nullable = false)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long goodId;

    @Column(name = "good_name", nullable = false)
    private String goodName;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "image", nullable = false)
    private String image;

}
