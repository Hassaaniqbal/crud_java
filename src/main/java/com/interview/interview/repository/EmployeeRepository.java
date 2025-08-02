package com.interview.interview.repository;

import com.interview.interview.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EmployeeRepository {
    private final Map<Long, Employee> employees = new HashMap<>();
    private final AtomicLong counter = new AtomicLong();

    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    public Employee findById(Long id) {
        return employees.get(id);
    }

    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            employee.setId(counter.incrementAndGet());
        }
        employees.put(employee.getId(), employee);
        return employee;
    }

    public void deleteById(Long id) {
        employees.remove(id);
    }
}