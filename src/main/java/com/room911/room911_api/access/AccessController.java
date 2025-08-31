package com.room911.room911_api.access;

import com.room911.room911_api.employees.Employee;
import com.room911.room911_api.employees.EmployeeRepository;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.time.*;
import java.util.*;

@RestController
@RequestMapping("/api/access")
public class AccessController {

    private final AccessLogRepository repo;
    private final EmployeeRepository empRepo;

    public AccessController(AccessLogRepository repo, EmployeeRepository empRepo) {
        this.repo = repo; this.empRepo = empRepo;
    }

    // Simular intento de acceso por internalId (como tu simulador frontend)
    @PostMapping("/simulate")
    public Map<String, Object> simulate(@RequestBody Map<String, String> body) {
        String internalId = body.getOrDefault("internalId", "").trim();
        Optional<Employee> empOpt = empRepo.findByInternalId(internalId);

        String status;
        UUID empId = null;
        String empName = null;

        if (empOpt.isEmpty()) {
            status = "NOT_REGISTERED";
        } else {
            Employee e = empOpt.get();
            empId = e.getId();
            empName = (e.getFirstName() + " " + e.getLastName()).trim();
            status = Boolean.TRUE.equals(e.getHasRoomAccess()) ? "GRANTED" : "DENIED";
        }

        AccessLog log = AccessLog.builder()
                .employeeId(empId)
                .internalId(internalId)
                .employeeName(empName)
                .status(status)
                .atTime(Instant.now())
                .build();
        repo.save(log);

        return Map.of("status", status, "log", log);
    }

    // Listado paginado con filtros desde/hasta (yyyy-MM-dd) y opcional por empleado
    @GetMapping("/logs")
    public Page<AccessLog> listLogs(
            @RequestParam(required = false) UUID employeeId,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size
    ) {
        Instant f = from != null ? LocalDate.parse(from).atStartOfDay(ZoneId.systemDefault()).toInstant() : Instant.EPOCH;
        Instant t = to != null ? LocalDate.parse(to).plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant().minusMillis(1)
                               : Instant.now();

        Pageable pageable = PageRequest.of(page, Math.min(size, 200), Sort.by(Sort.Direction.DESC, "atTime"));

        if (employeeId != null) {
            return repo.findByEmployeeIdAndAtTimeBetween(employeeId, f, t, pageable);
        }
        return repo.findByAtTimeBetween(f, t, pageable);
    }
}
