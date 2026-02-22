package com.theara.OperationalizationApplication.controller;

import com.theara.OperationalizationApplication.dto.employeesDTO;
import com.theara.OperationalizationApplication.exception.ApiResponse;
import com.theara.OperationalizationApplication.model.Employee_Model;
import com.theara.OperationalizationApplication.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Employee Management",description = "Operations related to employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee_Model>> create(@RequestBody employeesDTO request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.created(employeeService.create(request)));
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee_Model>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(employeeService.getAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Emp by ID", description = "Returns a single Emp")
    public ResponseEntity<ApiResponse<Employee_Model>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.getById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee_Model>> update(@PathVariable Long id, @RequestBody employeesDTO request) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.ok(ApiResponse.error(200, "Deleted successfully"));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Employee_Model>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String departmentId,
            @RequestParam(required = false) Boolean isActive)
    {
        return ResponseEntity.ok(ApiResponse.success(employeeService.search(keyword, departmentId, isActive)));
    }
}