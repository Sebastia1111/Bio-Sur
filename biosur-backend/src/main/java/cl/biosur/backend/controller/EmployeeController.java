package cl.biosur.backend.controller;

import cl.biosur.backend.model.Employee;
import cl.biosur.backend.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CRUD: Get All (Optionally filter by active status)
    @GetMapping
    public List<Employee> getAllEmployees(@RequestParam(required = false) Boolean active) {
        if (active != null) {
            return employeeRepository.findByActive(active);
        }
        return employeeRepository.findAll();
    }

    // CRUD: Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return employeeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // CRUD: Create
    @PostMapping
    public ResponseEntity<?> createEmployee(@Valid @RequestBody Employee employee) {
        if (employeeRepository.existsByRut(employee.getRut())) {
            return ResponseEntity.badRequest().body(Map.of("message", "RUT already exists"));
        }
        Employee savedEmployee = employeeRepository.save(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }

    // CRUD: Update
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee employeeDetails) {
        return employeeRepository.findById(id).map(existingEmployee -> {
            existingEmployee.setFullName(employeeDetails.getFullName());
            existingEmployee.setPosition(employeeDetails.getPosition());
            existingEmployee.setPhone(employeeDetails.getPhone());
            existingEmployee.setEmail(employeeDetails.getEmail());
            if (employeeDetails.getActive() != null) {
                existingEmployee.setActive(employeeDetails.getActive());
            }

            if (employeeDetails.getRut() != null && !employeeDetails.getRut().equals(existingEmployee.getRut())) {
                if (employeeRepository.existsByRut(employeeDetails.getRut())) {
                    return ResponseEntity.badRequest().body(Map.of("message", "RUT already exists"));
                }
                existingEmployee.setRut(employeeDetails.getRut());
            }

            Employee updatedEmployee = employeeRepository.save(existingEmployee);
            return ResponseEntity.ok((Object) updatedEmployee);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // CRUD: Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
