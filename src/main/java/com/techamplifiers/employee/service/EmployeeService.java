package com.techamplifiers.employee.service;

import com.techamplifiers.employee.entity.Employee;
import com.techamplifiers.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repository;

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public long getTotalSalary() {
        return repository.findAll().stream().mapToLong(Employee::getSalary).sum();
    }

    public Employee create(Employee employee) {
        employee.setId(null); // the database picks the id
        return repository.save(employee);
    }

    public Employee update(Long id, Employee changes) {
        Employee employee = getById(id);
        employee.setName(changes.getName());
        employee.setDepartment(changes.getDepartment());
        employee.setSalary(changes.getSalary());
        return repository.save(employee);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }
}
