package com.swykc.psw.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.List;

@Entity
@Table(name = "psw_pet")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
public class Pet {

    @Id
    @Column(name = "pet_id", nullable = false)
    @JsonSerialize(using = ToStringSerializer.class)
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

    @Column(name = "stream_url")
    private String streamUrl;

    @Column(name = "birth_date", nullable = false)
    private Long birthDate;

    @Column(name = "sale_status", nullable = false)
    @Schema(description = "表示宠物是否已售出，true表示已售出，false表示未售出。")
    private Boolean saleStatus;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "type_id", referencedColumnName = "type_id", nullable = false)
    private Type type;

    @OneToMany(mappedBy = "pet", fetch = FetchType.EAGER)
    @OrderBy("createdAt DESC")
    @JsonManagedReference
    private List<Comment> comments;

}
