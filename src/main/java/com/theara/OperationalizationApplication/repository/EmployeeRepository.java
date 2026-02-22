package com.theara.OperationalizationApplication.repository;

import com.theara.OperationalizationApplication.model.Employee_Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee_Model, Long> {

    // ── SEARCH
    @Query("""
        SELECT e FROM Employee_Model e
        WHERE (:keyword IS NULL OR
               LOWER(e.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
               LOWER(e.lastName)  LIKE LOWER(CONCAT('%', :keyword, '%')) OR
               LOWER(e.username)  LIKE LOWER(CONCAT('%', :keyword, '%')))
        AND (:departmentId IS NULL OR e.departmentId = :departmentId)
        AND (:isActive     IS NULL OR e.active       = :isActive)
    """)
    List<Employee_Model> searchEmployees(
            @Param("keyword")      String keyword,
            @Param("departmentId") String departmentId,
            @Param("isActive")     Boolean isActive
    );

}