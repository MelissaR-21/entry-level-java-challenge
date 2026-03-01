package com.challenge.api.service;

import com.challenge.api.model.Employee;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class EmployeeService {

    // Practical in-memory storage as requested
    private final Map<UUID, Employee> mockData = new HashMap<>();

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(mockData.values());
    }

    public Optional<Employee> getEmployeeByUuid(UUID uuid) {
        return Optional.ofNullable(mockData.get(uuid));
    }

    public Employee createEmployee(Employee employee) {
        if (employee.getUuid() == null) {
            employee.setUuid(UUID.randomUUID());
        }
        mockData.put(employee.getUuid(), employee);
        return employee;
    }
}