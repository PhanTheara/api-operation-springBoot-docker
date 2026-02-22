package com.theara.OperationalizationApplication.service;

import com.theara.OperationalizationApplication.dto.employeesDTO;
import com.theara.OperationalizationApplication.model.Employee_Model;

import java.util.List;

public interface EmployeeService {

    Employee_Model create(employeesDTO req);
    List<Employee_Model> getAll();
    Employee_Model getById(Long id);
    Employee_Model update(Long id, employeesDTO req);
    void delete(Long id);
    List<Employee_Model> search(String keyword, String departmentId, Boolean isActive);
}