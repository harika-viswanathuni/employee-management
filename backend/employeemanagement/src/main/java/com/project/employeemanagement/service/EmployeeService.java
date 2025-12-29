package com.project.employeemanagement.service;

import com.project.employeemanagement.entity.Employee;
import com.project.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee save(Employee emp){
        return repo.save(emp);
    }

    public Employee getById(Long id){
        return repo.findById(id).orElseThrow();
    }

    public Employee update(Long id, Employee e){
        Employee emp = getById(id);
        emp.setName(e.getName());
        emp.setEmail(e.getEmail());
        emp.setDepartment(e.getDepartment());
        emp.setSalary(e.getSalary());
        return repo.save(emp);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}
