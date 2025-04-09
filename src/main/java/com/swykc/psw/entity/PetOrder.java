package com.swykc.psw.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "psw_pet_order")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
public class PetOrder {

    @Id
    @Column(name = "pet_order_id", nullable = false)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long petOrderId;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
    @JoinColumn(name = "pet_id", referencedColumnName = "pet_id", nullable = false)
    private Pet pet;

    @Column(name = "shipping_status", nullable = false)
    @Schema(description = "表示宠物是否已发货，true表示已发货，false表示未发货。")
    private Boolean shippingStatus;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Long createdAt;

}
