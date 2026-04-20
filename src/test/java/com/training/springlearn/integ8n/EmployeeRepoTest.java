package com.training.springlearn.integ8n;

import com.training.springlearn.SpringlearnApplication;
import com.training.springlearn.entity.Employee;
import com.training.springlearn.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ContextConfiguration;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
@DataJpaTest
@ContextConfiguration(classes = SpringlearnApplication.class)
public class EmployeeRepoTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void setUp(){
        employeeRepository.save(
                new Employee("Priya","priya@gmail.com","Engineering",19240.0)
        );

        employeeRepository.save(
                new Employee("Rahul","rahul@gmail.com","HR",20202.35)
        );

        employeeRepository.save(
                new Employee("Meera","meera@gmail.com","Finance",34567.89)
        );
    }

    @Test
    void findByEmail_existingEmail_returnsEmployee(){
        Optional<Employee> res = employeeRepository.findByEmail("priya@gmail.com");

        assertThat(res).isPresent();
        assertThat(res.get().getName().equalsIgnoreCase("priya")).isTrue();
    }
}
