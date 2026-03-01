package com.challenge.api; // Ensure this matches your folder path

import com.challenge.api.model.Employee;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class EmployeeService {

    // Using a Map for practical mock storage
    private final Map<UUID, Employee> mockRepository = new HashMap<>();

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(mockRepository.values());
    }

    public Optional<Employee> getEmployeeByUuid(UUID uuid) {
        return Optional.ofNullable(mockRepository.get(uuid));
    }

    public Employee createEmployee(Employee employee) {
        if (employee.getUuid() == null) {
            employee.setUuid(UUID.randomUUID());
        }
        mockRepository.put(employee.getUuid(), employee);
        return employee;
    }
}
