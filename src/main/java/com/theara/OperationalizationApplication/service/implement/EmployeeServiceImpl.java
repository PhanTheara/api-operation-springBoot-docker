package com.theara.OperationalizationApplication.service.implement;

import com.theara.OperationalizationApplication.dto.employeesDTO;
import com.theara.OperationalizationApplication.model.Employee_Model;
import com.theara.OperationalizationApplication.repository.EmployeeRepository;
import com.theara.OperationalizationApplication.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    private final EmployeeRepository employeeRepository;

    // ── CREATE
    @Override
    @Transactional
    public Employee_Model create(employeesDTO req) {
        return employeeRepository.save(mapToModel(new Employee_Model(), req));
    }

    // ── GET ALL
    @Override
    public List<Employee_Model> getAll() {
        return employeeRepository.findAll();
    }

    // ── GET BY ID
    @Override
    public Employee_Model getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }

    // ── UPDATE
    @Override
    @Transactional
    public Employee_Model update(Long id, employeesDTO req) {
        Employee_Model existing = getById(id);
        return employeeRepository.save(mapToModel(existing, req));
    }

    // ── DELETE
    @Override
    @Transactional
    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    // ── SEARCH
    @Override
    public List<Employee_Model> search(String keyword, String departmentId, Boolean isActive) {
        return employeeRepository.searchEmployees(keyword, departmentId, isActive);
    }

    // ── MAPPER (reused by create & update)
    private Employee_Model mapToModel(Employee_Model employee, employeesDTO req) {
        employee.setFirstName(req.getFirstName());
        employee.setLastName(req.getLastName());
        employee.setNationality(req.getNationality());

        employee.setDepartmentId(req.getDepartmentId());
        employee.setUsername(req.getUsername());
        employee.setSalaryType(req.getSalaryType());
        employee.setRole(req.getRole());
        employee.setDepartmentName(req.getDepartmentName());
        employee.setPhotoPath(req.getPhotoPath());
        employee.setCity(req.getCity());
        employee.setNationalId(req.getNationalId());
        employee.setMiNumber(req.getMiNumber());
        employee.setPfNumber(req.getPfNumber());
        employee.setSsNumber(req.getSsNumber());
        employee.setPhoneNumber(req.getPhoneNumber());
        employee.setEmail(req.getEmail());
        employee.setBankName(req.getBankName());
        employee.setBankAccountNumber(req.getBankAccountNumber());
        employee.setActive(req.isActive());
        employee.setPermanent(req.isPermanent());
        employee.setProbation(req.isProbation());
        employee.setHasSystemAccess(req.isHasSystemAccess());
        employee.setHasBenefits(req.isHasBenefits());
        employee.setEducation(req.getEducation());
        employee.setMaritalStatus(req.getMaritalStatus());
        employee.setNumberOfChildren(req.getNumberOfChildren());
        employee.setRemarks(req.getRemarks());
        return employee;
    }
}