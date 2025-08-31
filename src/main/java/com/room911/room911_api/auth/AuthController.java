package com.room911.room911_api.auth;

import com.room911.room911_api.employees.Employee;
import com.room911.room911_api.employees.EmployeeRepository;
import com.room911.room911_api.sessions.EmployeeSession;
import com.room911.room911_api.sessions.EmployeeSessionRepository;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AdminUserRepository adminRepo;
    private final EmployeeRepository employeeRepo;
    private final EmployeeSessionRepository sessionRepo;

    public AuthController(AdminUserRepository adminRepo,
                          EmployeeRepository employeeRepo,
                          EmployeeSessionRepository sessionRepo) {
        this.adminRepo = adminRepo;
        this.employeeRepo = employeeRepo;
        this.sessionRepo = sessionRepo;
    }

    // Login ADMIN simple (DEV)
    @PostMapping("/admin")
    public Map<String, Object> adminLogin(@RequestBody Map<String, String> body) {
        String username = body.getOrDefault("username", "");
        String password = body.getOrDefault("password", "");
        var user = adminRepo.findByUsername(username)
                .filter(u -> u.getPassword().equals(password))
                .orElseThrow(() -> new RuntimeException("INVALID_CREDENTIALS"));
        // En un futuro, aquí emitirías JWT. Por ahora devolvemos datos básicos.
        return Map.of(
                "token", "dev-token",   // placeholder
                "user", Map.of("username", user.getUsername(), "role", user.getRole())
        );
    }

    // Empleado: abrir/retomar sesión por internalId
    @PostMapping("/employee/start")
    public Map<String, Object> employeeStart(@RequestBody Map<String, String> body) {
        String internalId = body.getOrDefault("internalId", "").trim();
        Employee emp = employeeRepo.findByInternalId(internalId)
                .orElseThrow(() -> new RuntimeException("NOT_FOUND"));

        var active = sessionRepo.findByEmployeeIdAndEndedAtIsNull(emp.getId()).orElse(null);
        if (active != null) {
            return Map.of("ok", true, "resumed", true, "employee", emp, "session", active);
        }

        EmployeeSession s = EmployeeSession.builder()
                .employeeId(emp.getId())
                .employeeName((emp.getFirstName() + " " + emp.getLastName()).trim())
                .internalId(emp.getInternalId())
                .startedAt(Instant.now())
                .build();
        sessionRepo.save(s);
        return Map.of("ok", true, "resumed", false, "employee", emp, "session", s);
    }

    // Empleado: cerrar sesión por internalId
    @PostMapping("/employee/end")
    public Map<String, Object> employeeEnd(@RequestBody Map<String, String> body) {
        String internalId = body.getOrDefault("internalId", "").trim();
        Employee emp = employeeRepo.findByInternalId(internalId)
                .orElseThrow(() -> new RuntimeException("NOT_FOUND"));
        var active = sessionRepo.findByEmployeeIdAndEndedAtIsNull(emp.getId())
                .orElseThrow(() -> new RuntimeException("NO_ACTIVE_SESSION"));
        active.setEndedAt(Instant.now());
        sessionRepo.save(active);
        return Map.of("ok", true);
    }
}
