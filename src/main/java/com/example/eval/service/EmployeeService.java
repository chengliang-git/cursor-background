package com.example.eval.service;

import com.example.eval.domain.Department;
import com.example.eval.domain.Employee;
import com.example.eval.dto.EmployeeDTO;
import com.example.eval.repository.DepartmentRepository;
import com.example.eval.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeService {

	private final EmployeeRepository employeeRepository;
	private final DepartmentRepository departmentRepository;

	public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
		this.employeeRepository = employeeRepository;
		this.departmentRepository = departmentRepository;
	}

	public Employee create(EmployeeDTO dto) {
		Department dept = departmentRepository.findById(dto.getDepartmentId())
				.orElseThrow(() -> new IllegalArgumentException("Department not found"));
		Employee e = new Employee();
		e.setName(dto.getName());
		e.setJobTitle(dto.getJobTitle());
		e.setDepartment(dept);
		return employeeRepository.save(e);
	}

	public Employee update(Long id, EmployeeDTO dto) {
		Employee e = employeeRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Employee not found"));
		Department dept = departmentRepository.findById(dto.getDepartmentId())
				.orElseThrow(() -> new IllegalArgumentException("Department not found"));
		e.setName(dto.getName());
		e.setJobTitle(dto.getJobTitle());
		e.setDepartment(dept);
		return employeeRepository.save(e);
	}

	public void delete(Long id) {
		employeeRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	public List<Employee> list() {
		return employeeRepository.findAll();
	}
}

