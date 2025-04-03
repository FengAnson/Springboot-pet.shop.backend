package com.swykc.psw.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Entity
@Table(name = "psw_notice")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
@EnableJpaAuditing
public class Notice {

    @Id
    @Column(name = "notice_id", nullable = false)
    private Long noticeId;

    @Column(name = "title", nullable = false, unique = true)
    private String title;

    @Column(name = "content", nullable = false, unique = true)
    private String content;

    @CreatedDate
    @Column(name = "notice_date", nullable = false, updatable = false)
    private Long noticeDate;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User user;

}
