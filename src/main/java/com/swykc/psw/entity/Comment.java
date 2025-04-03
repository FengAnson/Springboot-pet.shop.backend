package com.swykc.psw.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "psw_comment")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
public class Comment {

    @Id
    @Column(name = "comment_id", nullable = false)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long commentId;

    @Column(name = "comment", nullable = false)
    private String comment;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    @JsonIgnoreProperties({"password","sex","age","phone","email","role","enabled","authorities","accountNonLocked","accountNonExpired","credentialsNonExpired"})
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pet_id", referencedColumnName = "pet_id", nullable = false)
    @JsonIgnore()
    @JsonIgnoreProperties({"comments"})
    private Pet pet;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Long createdAt;

}
