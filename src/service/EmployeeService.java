package service;

import java.util.List;
import java.util.Optional;
import model.Employee;
import repository.EmployeeRepository;

public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee addEmployee(Employee employee) {
        if (employee.getName() == null || employee.getName().isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (employee.getSalary() <= 0) {
            throw new IllegalArgumentException("Salary must be positive");
        }
        return repository.save(employee);
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public boolean deleteEmployee(Long id) {
        return repository.deleteById(id);
    }

    public Employee updateSalary(Long id, double newSalary) {
        if (newSalary <= 0) {
            throw new IllegalArgumentException("Salary must be positive");
        }
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        employee.setSalary(newSalary);
        return repository.save(employee);
    }
}