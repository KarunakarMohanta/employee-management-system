package com.example.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import com.example.backend.model.Employee;
import com.example.backend.model.Response;
import com.example.backend.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    public ResponseEntity<Response<List<Employee>>> getAllEmployees() {
        try {
            List<Employee> employees = employeeRepository.findAll();
            Response<List<Employee>> response = new Response<> (true, "Employees fetched successfully", employees);
            return ResponseEntity.ok(response);
        }catch(Exception e) {
            Response<List<Employee>> response = new Response<>(List.of(e.getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<Response<Employee>> createEmployee(@RequestBody Employee employee) {
        try {
            if (employee.getFirstName() == null || employee.getFirstName().isEmpty()) {
                Response<Employee> response = new Response<>(List.of("First name is required"));
                return ResponseEntity.badRequest().body(response);
            }

            Employee savedEmployee = employeeRepository.save(employee);
            Response<Employee> response = new Response<>(true, "Employee added successfully", savedEmployee);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            Response<Employee> response = new Response<>(List.of(e.getMessage()));
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Response<Employee>> updateEmployee(
        @PathVariable Long id,
        @RequestBody Employee employeeDetails) {
            try {
                Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
            
        
        
        // Update fields
        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setMobileNumber(employeeDetails.getMobileNumber());
        employee.setJoiningDate(employeeDetails.getJoiningDate()); 
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setSalary(employeeDetails.getSalary());

        Employee updatedEmployee = employeeRepository.save(employee);
        Response<Employee> response = new Response<>(true, "Employee updated successfully", updatedEmployee);
        return ResponseEntity.ok(response);
    } catch (RuntimeException e) {
        Response<Employee> response = new Response<>(List.of(e.getMessage()));
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body (response);
    } catch (Exception e) {
        Response<Employee> response = new Response<>(List.of(e.getMessage()));
        return ResponseEntity.badRequest().body(response);
    }
 }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteEmployee(@PathVariable Long id) {
        try {
            Employee employee = employeeRepository.findById(id)
                 .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

            employeeRepository.delete(employee);
            Response<Void> response = new Response<>(true, "Employee deleted successfully", null);
            return ResponseEntity.ok(response);     
        } catch (RuntimeException e) {
            Response<Void> response = new Response<>(List.of(e.getMessage()));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        } catch (Exception e) {
            Response<Void> response = new Response<>(List.of(e.getMessage()));
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Response<Employee>> getEmployeeById(@PathVariable Long id) {
        try {
            Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

            Response<Employee> response = new Response<>(true, "Employee fetched successfully", employee);
            return ResponseEntity.ok(response);    
        } catch (RuntimeException e) {
            Response<Employee> response = new Response<>(List.of(e.getMessage()));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<Response<String>> test() {
        Response<String> response = new Response<>(true, "API is working", "Employee API Working");
        return ResponseEntity.ok(response);
    }
    
}