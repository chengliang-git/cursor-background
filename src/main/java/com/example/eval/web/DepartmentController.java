package com.example.eval.web;

import com.example.eval.domain.Department;
import com.example.eval.dto.DepartmentDTO;
import com.example.eval.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

	private final DepartmentService departmentService;

	public DepartmentController(DepartmentService departmentService) {
		this.departmentService = departmentService;
	}

	@PostMapping
	public ResponseEntity<Department> create(@Valid @RequestBody DepartmentDTO dto) {
		Department saved = departmentService.create(dto);
		return ResponseEntity.created(URI.create("/api/departments/" + saved.getId())).body(saved);
	}

	@PutMapping("/{id}")
	public Department update(@PathVariable Long id, @Valid @RequestBody DepartmentDTO dto) {
		return departmentService.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		departmentService.delete(id);
	}

	@GetMapping
	public List<Department> list() {
		return departmentService.list();
	}
}

