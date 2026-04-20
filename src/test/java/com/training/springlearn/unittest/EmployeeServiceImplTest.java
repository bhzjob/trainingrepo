package com.training.springlearn.unittest;

import com.training.springlearn.dto.EmployeeDTO;
import com.training.springlearn.entity.Employee;
import com.training.springlearn.exception.DuplicateEmailException;
import com.training.springlearn.exception.EmployeeNotFoundException;
import com.training.springlearn.exception.ResourceNotFoundException;
import com.training.springlearn.repository.EmployeeRepository;
import com.training.springlearn.service.EmployeeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee sample;
    private EmployeeDTO reqDTO=new EmployeeDTO();

    @BeforeEach
    void setUp(){
         sample = new Employee(
                "Rakshith","raks@emplo.com","HR",20002.2);

         setId(sample , 100L);

         reqDTO.setId(sample.getId());
         reqDTO.setName(sample.getName());
         reqDTO.setDepartment(sample.getDepartment());
         reqDTO.setEmail(sample.getEmail());
         reqDTO.setSalary(sample.getSalary());
    }

    @Test
    @DisplayName("addEmployee: success -> save and returns DTO")
    void addEmployee_success_returnMappedDTO(){
        when(employeeRepository.existsByEmail(anyString())).thenReturn(false);

        when(employeeRepository.save(any(Employee.class))).thenReturn(sample);

        EmployeeDTO resultDTO = employeeService.addEmployee(reqDTO);

        assertThat(resultDTO).isNotNull();
        assertThat(resultDTO.getName()).isEqualTo("Rakshith");

        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    @DisplayName("duplicateEmail: success -> duplicateEx")
    void addEmployee_duplicateEmail_throwsException(){
        when(employeeRepository.existsByEmail("raks@emplo.com")).thenReturn(true);

        assertThrows(DuplicateEmailException.class,() ->{
            employeeService.addEmployee(reqDTO);
                },"Checked for dupe"
        );
        verify(employeeRepository,never()).save(any());
        System.out.println("Thrown exception");
    }

    @Test
    @DisplayName("getEmployee: success -> return DTO")
    void getEmployee_success_returnMappedDTO(){
        when(employeeRepository.findById(100L)).thenReturn(Optional.of(sample));

        EmployeeDTO result  = employeeService.getEmployeeById(100L);

        assertThat(result.getId()).isEqualTo(100L);
        assertThat(result.getName()).isEqualTo("Rakshith");

        System.out.println(result);
    }

    @Test
    @DisplayName("getEmployee : userNotExsists -> return ResourceNotFoundEx")
    void getEmployee_resourceNotFound_returnError(){
        when(employeeRepository.findById(101L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                ()->{
            employeeService.getEmployeeById(101L);
                },"User not found!");
    }


    @Test
    @DisplayName("deleteEmployee: exists -> calls deleteById")
    void deleteEmployee_exists_deletebyId(){

        when(employeeRepository.existsById(100L)).thenReturn(true);

        employeeService.deleteEmployee(100L);

        verify(employeeRepository).deleteById(100L);
    }

    @Test
    @DisplayName("deleteEmployee: does not exist -> resource not found ex")
    void deleteEmployee_not_exists_returnError(){
        when(employeeRepository.existsById(101L)).thenReturn(false);

        assertThrows(EmployeeNotFoundException.class,()->{
         employeeService.deleteEmployee(101L);
        });

        verify(employeeRepository,never()).deleteById(101L);
    }

    //updateEmployee
    @Test
    @DisplayName("updateEmployee: success -> exists and then update")
    void updateEmployee_if_exists_returnDTO(){
        when(employeeRepository.existsById(101L)).thenReturn(true);

    }


    private void setId(Employee sample, long l) {

        try{
            var field = Employee.class.getDeclaredField("id");
            field.setAccessible(true);
            field.set(sample,l);
        }
        catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
