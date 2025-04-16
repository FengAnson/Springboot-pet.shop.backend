//package com.swykc.psw.entity;
//
//import com.fasterxml.jackson.databind.annotation.JsonSerialize;
//import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
//import jakarta.persistence.*;
//import lombok.Data;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.jpa.domain.support.AuditingEntityListener;
//
//@Entity
//@Table(name = "psw_health_record")
//@EntityListeners(AuditingEntityListener.class)
//@Data
//@Configuration
//public class HealthRecord {
//
//    @Id
//    @Column(name = "health_record_id", nullable = false)
//    @JsonSerialize(using = ToStringSerializer.class)
//    private Long healthRecordId;
//
//    @ManyToOne(cascade = CascadeType.MERGE)
//    @JoinColumn(name = "pet_id", nullable = false)
//    private Pet pet;
//
//    @Column(name = "record_infos", columnDefinition = "TEXT")
////    @JdbcTypeCode(SqlTypes.JSON)
//    private String recordInfos;
//
//}
