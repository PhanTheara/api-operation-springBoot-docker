package com.theara.OperationalizationApplication.service;

import com.theara.OperationalizationApplication.dto.EmployeeRequest;
import com.theara.OperationalizationApplication.dto.EmployeeResponse;
import com.theara.OperationalizationApplication.model.Employee_Model;

import java.util.List;

public interface EmployeeService {

    Employee_Model create(EmployeeRequest req);
    List<EmployeeResponse> getAll();
//   PaginationResponse<Employee_Model> getAll(int page, int size);
    Employee_Model getById(Long id);
    Employee_Model update(Long id, EmployeeRequest req);
    void delete(Long id);
    List<Employee_Model> search(String keyword, String departmentId, Boolean isActive);
}