package com.swykc.psw.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Entity
@Table(name = "psw_role")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
@EnableJpaAuditing
public class Role {

    @Id
    @Column(name = "role_id", nullable = false)
    private Long roleId;

    @Column(name = "role", nullable = false, unique = true)
    private String role;

    public enum Type {
        ROLE_ADMIN("ROLE_ADMIN"),
        ROLE_USER("ROLE_USER");

        private final String value;

        Type(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return value;
        }

        @JsonCreator
        public static Type fromValue(String value) {
            for (Type role : Type.values()) {
                if (role.value.equals(value)) {
                    return role;
                }
            }
            throw new IllegalArgumentException("Unknown RoleType: " + value);
        }
    }

}
