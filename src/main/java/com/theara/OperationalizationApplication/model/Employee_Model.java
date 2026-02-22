package com.theara.OperationalizationApplication.model;

import com.theara.OperationalizationApplication.common.model.baseModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "employees")
public class Employee_Model extends baseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String nationality;
    private String gender;       // ✅ changed from int to String
    private String grade;        // ✅ changed from int to String
    private String level;        // ✅ changed from int to String
    private String position;     // ✅ changed from int to String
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
    private boolean active;       // ✅ removed "is" prefix
    private boolean permanent;    // ✅ removed "is" prefix
    private boolean probation;    // ✅ removed "is" prefix
    private boolean hasSystemAccess;
    private boolean hasBenefits;
    private String education;
    private String maritalStatus;
    private int numberOfChildren;
    private String remarks;
}