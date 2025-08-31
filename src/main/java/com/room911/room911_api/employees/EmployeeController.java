package com.room911.room911_api.employees;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository repo;

    public EmployeeController(EmployeeRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Employee> list() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Employee get(@PathVariable UUID id) {
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public Employee create(@RequestBody Employee e) {
        return repo.save(e);
    }

    @PatchMapping("/{id}")
    public Employee update(@PathVariable UUID id, @RequestBody Employee patch) {
        Employee e = repo.findById(id).orElseThrow();
        if (patch.getFirstName() != null) e.setFirstName(patch.getFirstName());
        if (patch.getLastName() != null) e.setLastName(patch.getLastName());
        if (patch.getDepartment() != null) e.setDepartment(patch.getDepartment());
        if (patch.getJobTitle() != null) e.setJobTitle(patch.getJobTitle());
        if (patch.getShift() != null) e.setShift(patch.getShift());
        if (patch.getHasRoomAccess() != null) e.setHasRoomAccess(patch.getHasRoomAccess());
        if (patch.getDocumentId() != null) e.setDocumentId(patch.getDocumentId());
        if (patch.getPhone() != null) e.setPhone(patch.getPhone());
        if (patch.getEmail() != null) e.setEmail(patch.getEmail());
        if (patch.getContractType() != null) e.setContractType(patch.getContractType());
        if (patch.getSupervisorName() != null) e.setSupervisorName(patch.getSupervisorName());
        if (patch.getSupervisorPhone() != null) e.setSupervisorPhone(patch.getSupervisorPhone());
        if (patch.getServiceStartDate() != null) e.setServiceStartDate(patch.getServiceStartDate());
        if (patch.getServiceEndDate() != null) e.setServiceEndDate(patch.getServiceEndDate());
        if (patch.getNotes() != null) e.setNotes(patch.getNotes());
        return repo.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        repo.deleteById(id);
    }
}
