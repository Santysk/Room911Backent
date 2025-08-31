package com.room911.room911_api.employees;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "employees")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String internalId;

    private String firstName;
    private String lastName;
    private String department;
    private String jobTitle;
    private String shift;
    private Boolean hasRoomAccess = Boolean.TRUE;

    // Datos de servicio (puedes ampliarlos luego)
    private String documentId;
    private String phone;
    private String email;
    private String contractType;
    private String supervisorName;
    private String supervisorPhone;
    private String serviceStartDate; // yyyy-MM-dd
    private String serviceEndDate;   // yyyy-MM-dd (opcional)
    private String notes;
}
