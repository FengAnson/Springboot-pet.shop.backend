package com.swykc.psw.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "psw_forum")
@EntityListeners(AuditingEntityListener.class)
@Data
@Configuration
public class Forum {

    @Id
    @Column(name = "forum_id", nullable = false)
    @JsonSerialize(using = ToStringSerializer.class)
    private Long forumId;

    @Column(name = "forum_title", nullable = false, unique = true)
    private String forumTitle;

    @Column(name = "forum_content", nullable = false)
    private String forumContent;

    @Column(name = "forum_image", nullable = false)
    private String forumImage;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Long createdAt;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "create_by", referencedColumnName = "user_id", nullable = false)
    private User createBy;
}
