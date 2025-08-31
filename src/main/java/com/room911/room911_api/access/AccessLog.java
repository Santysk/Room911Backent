package com.room911.room911_api.access;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "access_logs",
       indexes = {
           @Index(name = "idx_access_employee", columnList = "employeeId"),
           @Index(name = "idx_access_at", columnList = "atTime")
       })
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AccessLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID employeeId;     // puede ser null si NOT_REGISTERED
    private String internalId;
    private String employeeName; // redundante para listados

    @Column(nullable = false)
    private String status; // "GRANTED" | "DENIED" | "NOT_REGISTERED"

    @Column(nullable = false)
    private Instant atTime;
}
