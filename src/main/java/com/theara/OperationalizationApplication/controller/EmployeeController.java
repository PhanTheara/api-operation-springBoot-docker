package com.theara.OperationalizationApplication.controller;

import com.theara.OperationalizationApplication.dto.EmployeeRequest;
import com.theara.OperationalizationApplication.dto.EmployeeResponse;
import com.theara.OperationalizationApplication.exception.ApiResponse;
import com.theara.OperationalizationApplication.model.Employee_Model;
import com.theara.OperationalizationApplication.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/employees")
@CrossOrigin(origins = "*")
@Tag(name = "Employee Management", description = "Operations related to employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    @Operation(summary = "Create Employee")
    public ResponseEntity<ApiResponse<Employee_Model>> create(@RequestBody EmployeeRequest request) {
        try {
            log.info("Create Employee");
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.created(employeeService.create(request)));
        }catch (Exception ex){
            log.error("Create Employee", ex);
            return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }

//    @GetMapping
//    @Operation(summary = "Get All Employees")
//    public ResponseEntity<ApiResponse<List<Employee_Model>>> getAll() {
//        try {
//            return ResponseEntity.ok(ApiResponse.success(employeeService.getAll()));
//        }catch (Exception ex){
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//        }
//    }

    @GetMapping
    public List<EmployeeResponse> getAll() {
        return employeeService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Employee by ID", description = "Returns a single employee")
    public ResponseEntity<ApiResponse<Employee_Model>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.getById(id)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Employee")
    public ResponseEntity<ApiResponse<Employee_Model>> update(@PathVariable Long id, @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Employee")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @GetMapping("/search")
    @Operation(summary = "Search Employees")
    public ResponseEntity<ApiResponse<List<Employee_Model>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String departmentId,
            @RequestParam(required = false) Boolean isActive) {
        return ResponseEntity.ok(ApiResponse.success(employeeService.search(keyword, departmentId, isActive)));
    }
}