package com.theara.OperationalizationApplication.service.handler;

import com.theara.OperationalizationApplication.dto.EmployeeResponse;
import com.theara.OperationalizationApplication.model.Employee_Model;
import org.springframework.stereotype.Service;

@Service
public class EmployeeHandlerService {

    public EmployeeResponse convertEmployeeResponse(Employee_Model employee) {

        if (employee == null) {
            return null;
        }
        return new EmployeeResponse(
                employee.getFirstName(),
                employee.getLastName(),
                employee.getNationality(),
                employee.getDepartmentId(),
                employee.getUsername(),
                employee.getSalaryType(),
                employee.getRole(),
                employee.getDepartmentName(),
                employee.getPhotoPath(),
                employee.getCity(),
                employee.getNationalId(),
                employee.getMiNumber(),
                employee.getPfNumber(),
                employee.getSsNumber(),
                employee.getPhoneNumber(),
                employee.getEmail(),
                employee.getBankName(),
                employee.getBankAccountNumber(),
                employee.isActive(),
                employee.isPermanent(),
                employee.isProbation(),
                employee.isHasSystemAccess(),
                employee.isHasBenefits(),
                employee.getEducation(),
                employee.getMaritalStatus(),
                employee.getNumberOfChildren(),
                employee.getRemarks()
        );
    }
}