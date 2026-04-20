package com.training.springlearn.integ8n;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.training.springlearn.SpringlearnApplication;
import com.training.springlearn.controller.EmployeeController;
import com.training.springlearn.dto.EmployeeDTO;
import com.training.springlearn.entity.Employee;
import com.training.springlearn.service.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = SpringlearnApplication.class)
@AutoConfigureMockMvc
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeServiceImpl employeeService;


    @Test
    void getEmployeeById_found_returns200withBody() throws Exception {
        EmployeeDTO employeeDTO = buildSampleResponse(10L, "Priya");

        when(employeeService.getEmployeeById(10L)).thenReturn(employeeDTO);

        mockMvc.perform(get("/api/employees/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.name").value("Priya"));

        verify(employeeService).getEmployeeById(10L);
    }



    private EmployeeDTO buildSampleResponse(Long id, String name) {
        Employee fakeEmployee = new Employee(
                name,
                name.toLowerCase() + "@co.com",
                "Engineering",
                85000.0
        );
        try {
            var idField = Employee.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.set(fakeEmployee, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return toDto(fakeEmployee);
    }

    private EmployeeDTO toDto(Employee employee) {
        return EmployeeDTO.builder()
                .id(employee.getId())
                .name(employee.getName())
                .department(employee.getDepartment())
                .email(employee.getEmail())
                .salary(employee.getSalary())
                .build();
    }
}