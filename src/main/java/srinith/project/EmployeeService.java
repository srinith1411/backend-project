package srinith.project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Get employee by ID
    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    // Add a new employee
    public Employee addEmployee(Employee emp) {
        return repository.save(emp);
    }

    // Update existing employee
    public Optional<Employee> updateEmployee(Long id, Employee updatedEmp) {
        return repository.findById(id).map(emp -> {
            emp.setName(updatedEmp.getName());
            emp.setDepartment(updatedEmp.getDepartment());
            return repository.save(emp);
        });
    }

    // Delete employee
    public boolean deleteEmployee(Long id) {
        return repository.findById(id).map(emp -> {
            repository.delete(emp);
            return true;
        }).orElse(false);
    }
}