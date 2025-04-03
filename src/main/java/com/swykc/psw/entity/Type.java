package com.swykc.psw.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "psw_type")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
public class Type {

    @Id
    @Column(name = "type_id", nullable = false)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long typeId;

    @Column(name = "type_name", nullable = false, unique = true)
    private String typeName;

    @Column(name = "type_feature", nullable = false, unique = true)
    private String typeFeature;

}
