package com.room911.room911_api.sessions;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "employee_sessions",
       indexes = {
           @Index(name = "idx_session_employee", columnList = "employeeId"),
           @Index(name = "idx_session_started", columnList = "startedAt")
       })
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmployeeSession {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID employeeId;
    private String employeeName;
    private String internalId;

    private Instant startedAt;
    private Instant endedAt;
}
