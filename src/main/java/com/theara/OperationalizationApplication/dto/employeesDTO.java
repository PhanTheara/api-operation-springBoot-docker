package com.theara.OperationalizationApplication.dto;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class employeesDTO {

    private String firstName;
    private String lastName;
    private String nationality;
    private int    gender;       // ✅ back to int (procedure requires it)
    private int    grade;        // ✅ back to int
    private int    level;        // ✅ back to int
    private int    position;     // ✅ back to int
    private String departmentId;
    private String username;
    private String salaryType;
    private String role;
    private String departmentName;
    private String photoPath;
    private String city;
    private String nationalId;
    private String miNumber;
    private String pfNumber;
    private String ssNumber;
    private String phoneNumber;
    private String email;
    private String bankName;
    private String bankAccountNumber;
    private boolean active;      // ✅ no "is" prefix
    private boolean permanent;   // ✅ no "is" prefix
    private boolean probation;   // ✅ no "is" prefix
    private boolean hasSystemAccess;
    private boolean hasBenefits;
    private String education;
    private String maritalStatus;
    private int    numberOfChildren;
    private String remarks;
}