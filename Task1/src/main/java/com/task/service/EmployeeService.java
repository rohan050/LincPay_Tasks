package com.task.service;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.task.jpa.entity.Employee;

@Service
public interface EmployeeService {

	ResponseEntity<List<Employee>> getAllEmployees();
	ResponseEntity<Optional<Employee>> getEmployeeById(int id);
	ResponseEntity<Employee> addEmployee(Employee employee);
    ResponseEntity<Void> deleteEmployee(int id);
    ResponseEntity<Employee> updateEmployee(Employee employee, int id);
}
