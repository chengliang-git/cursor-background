package com.example.eval.web;

import com.example.eval.domain.Employee;
import com.example.eval.dto.EmployeeDTO;
import com.example.eval.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@PostMapping
	public ResponseEntity<Employee> create(@Valid @RequestBody EmployeeDTO dto) {
		Employee saved = employeeService.create(dto);
		return ResponseEntity.created(URI.create("/api/employees/" + saved.getId())).body(saved);
	}

	@PutMapping("/{id}")
	public Employee update(@PathVariable Long id, @Valid @RequestBody EmployeeDTO dto) {
		return employeeService.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		employeeService.delete(id);
	}

	@GetMapping
	public List<Employee> list() {
		return employeeService.list();
	}
}

