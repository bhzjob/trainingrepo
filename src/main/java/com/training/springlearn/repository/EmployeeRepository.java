package com.training.springlearn.repository;

import com.training.springlearn.entity.Employee;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    Page<Employee> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Employee> findByDepartmentContainingIgnoreCase(String department, Pageable pageable);

    void deleteById(@NonNull Long id);

    Page<Employee> findByNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(String keyword, String keyword1, Pageable pageable);

    boolean existsByEmail(@NotBlank(message = "Email is required") @Email(message = "Email is not valid") String email);

    Optional<Employee> findByEmail(String s);

    List<Employee> findTop6By();
}

