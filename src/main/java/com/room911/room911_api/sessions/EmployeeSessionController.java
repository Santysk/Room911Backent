package com.room911.room911_api.sessions;

import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/sessions")
public class EmployeeSessionController {

    private final EmployeeSessionRepository repo;

    public EmployeeSessionController(EmployeeSessionRepository repo) {
        this.repo = repo;
    }

    // Listado por empleado
    @GetMapping("/employee/{employeeId}")
    public List<EmployeeSession> byEmployee(@PathVariable UUID employeeId) {
        return repo.findByEmployeeIdOrderByStartedAtDesc(employeeId);
    }

    // Activas
    @GetMapping("/active")
    public List<EmployeeSession> active() {
        return repo.findByEndedAtIsNull();
    }

    // (Opcional) Iniciar desde admin
    @PostMapping("/start")
    public EmployeeSession start(@RequestBody EmployeeSession s) {
        s.setStartedAt(Instant.now());
        return repo.save(s);
    }

    // (Opcional) Finalizar desde admin
    @PostMapping("/end/{sessionId}")
    public Map<String, Object> end(@PathVariable UUID sessionId) {
        var s = repo.findById(sessionId).orElseThrow();
        s.setEndedAt(Instant.now());
        repo.save(s);
        return Map.of("ok", true);
    }
}
