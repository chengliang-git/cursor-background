package com.example.assessment.web;

import com.example.assessment.domain.Employee;
import com.example.assessment.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeRepository repository;

    @GetMapping
    public List<Employee> list() {
        return repository.findAll();
    }

    @GetMapping("/by-dept/{deptId}")
    public List<Employee> listByDept(@PathVariable Long deptId) {
        return repository.findByDepartmentId(deptId);
    }

    @PostMapping
    public Employee create(@RequestBody Employee e) {
        return repository.save(e);
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee e) {
        e.setId(id);
        return repository.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}

