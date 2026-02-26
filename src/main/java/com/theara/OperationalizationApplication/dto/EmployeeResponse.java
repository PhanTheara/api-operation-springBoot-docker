package com.theara.OperationalizationApplication.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EmployeeResponse {

    private String firstName;
    private String lastName;
    private String nationality;
    private int    gender;
    private int    grade;
    private int    level;
    private int    position;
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
    private boolean active;
    private boolean permanent;
    private boolean probation;
    private boolean hasSystemAccess;
    private boolean hasBenefits;
    private String education;
    private String maritalStatus;
    private int    numberOfChildren;
    private String remarks;


    public EmployeeResponse(String firstName, String lastName, String nationality, String departmentId, String username, String salaryType, String role, String departmentName, String photoPath, String city, String nationalId, String miNumber, String pfNumber, String ssNumber, String phoneNumber, String email, String bankName, String bankAccountNumber, boolean active, boolean permanent, boolean probation, boolean hasSystemAccess, boolean hasBenefits, String education, String maritalStatus, int numberOfChildren, String remarks) {
    }
}
