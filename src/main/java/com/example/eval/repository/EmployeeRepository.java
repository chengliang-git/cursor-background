package com.example.eval.repository;

import com.example.eval.domain.Department;
import com.example.eval.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	List<Employee> findByDepartment(Department department);
}

