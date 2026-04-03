package org.Employee.Employee;

import org.Employee.Employee.DTO.EmployeeRequestDTO;
import org.Employee.Exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public Employee create(EmployeeRequestDTO req) {
        Employee e = new Employee();
        e.setName(req.getName());
        e.setDepartment(req.getDepartment());
        e.setRole(req.getRole());
        e.setJoiningDate(req.getJoiningDate());
        return repo.save(e);
    }

    public List<Employee> filter(String dept, Double minRating) {
        return repo.filterEmployees(dept, minRating);
    }

    public Employee getByIdOrThrow(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }
}
