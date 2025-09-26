package com.example.assessment.web;

import com.example.assessment.domain.Department;
import com.example.assessment.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
@Validated
public class DepartmentController {
    private final DepartmentRepository repository;

    @GetMapping
    public List<Department> list() {
        return repository.findAll();
    }

    @PostMapping
    public Department create(@RequestBody Department d) {
        return repository.save(d);
    }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department d) {
        d.setId(id);
        return repository.save(d);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

