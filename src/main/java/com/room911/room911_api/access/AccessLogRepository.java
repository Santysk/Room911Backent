package com.room911.room911_api.access;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.UUID;

public interface AccessLogRepository extends JpaRepository<AccessLog, UUID> {
    Page<AccessLog> findByEmployeeIdAndAtTimeBetween(UUID employeeId, Instant from, Instant to, Pageable pageable);
    Page<AccessLog> findByAtTimeBetween(Instant from, Instant to, Pageable pageable);
}
