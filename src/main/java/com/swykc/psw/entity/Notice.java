package com.swykc.psw.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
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
    @JsonSerialize(using = ToStringSerializer.class)
    private Long noticeId;

    @Column(name = "notice_title", nullable = false, unique = true)
    private String noticeTitle;

    @Column(name = "notice_content", nullable = false)
    private String noticeContent;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Long createdAt;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "create_by", referencedColumnName = "user_id", nullable = false)
    private User createBy;

}
