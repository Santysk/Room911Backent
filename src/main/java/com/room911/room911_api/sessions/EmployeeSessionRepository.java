package com.room911.room911_api.sessions;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EmployeeSessionRepository extends JpaRepository<EmployeeSession, UUID> {
    Optional<EmployeeSession> findByEmployeeIdAndEndedAtIsNull(UUID employeeId);
    List<EmployeeSession> findByEmployeeIdOrderByStartedAtDesc(UUID employeeId);
    List<EmployeeSession> findByEndedAtIsNull();
}
