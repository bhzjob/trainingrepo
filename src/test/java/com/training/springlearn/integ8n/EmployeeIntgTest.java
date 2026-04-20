package com.training.springlearn.integ8n;

import com.training.springlearn.SpringlearnApplication;
import com.training.springlearn.dto.EmployeeDTO;
import com.training.springlearn.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = SpringlearnApplication.class)
public class EmployeeIntgTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private EmployeeRepository employeeRepository;

    @BeforeEach
    void cleanDB(){
        employeeRepository.deleteAll();
    }

    @Test
    void createAndRetrieveEmployee_fullRoundTrip() {
        // Create
        EmployeeDTO request = buildValidRequest();
        ResponseEntity<EmployeeDTO> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/api/employees",
                request,
                EmployeeDTO.class
        );
        System.out.println(createResponse.getBody());
        System.out.println(createResponse.getStatusCode());

        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long id = createResponse.getBody().getId();
        assertThat(id).isNotNull();

        // Retrieve
        ResponseEntity<EmployeeDTO> getResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/employees/" + id,
                EmployeeDTO.class
        );

        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResponse.getBody().getName()).isEqualTo("Priya");
    }

    private EmployeeDTO buildValidRequest() {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setName("Priya");
        dto.setEmail("priya@co.com");
        dto.setDepartment("Engineering");
        dto.setSalary(85000.0);
        return dto;
    }
}
