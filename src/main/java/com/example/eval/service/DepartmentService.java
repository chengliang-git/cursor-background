package com.example.eval.service;

import com.example.eval.domain.Department;
import com.example.eval.dto.DepartmentDTO;
import com.example.eval.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DepartmentService {

	private final DepartmentRepository departmentRepository;

	public DepartmentService(DepartmentRepository departmentRepository) {
		this.departmentRepository = departmentRepository;
	}

	public Department create(DepartmentDTO dto) {
		Department d = new Department();
		d.setName(dto.getName());
		d.setDescription(dto.getDescription());
		return departmentRepository.save(d);
	}

	public Department update(Long id, DepartmentDTO dto) {
		Department d = departmentRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Department not found"));
		d.setName(dto.getName());
		d.setDescription(dto.getDescription());
		return departmentRepository.save(d);
	}

	public void delete(Long id) {
		departmentRepository.deleteById(id);
	}

	@Transactional(readOnly = true)
	public List<Department> list() {
		return departmentRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Optional<Department> findById(Long id) {
		return departmentRepository.findById(id);
	}
}

