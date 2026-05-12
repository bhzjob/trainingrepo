package com.training.springlearn.service;

import com.training.springlearn.dto.EmployeeDTO;
import com.training.springlearn.entity.Employee;
import com.training.springlearn.exception.DuplicateEmailException;
import com.training.springlearn.exception.EmployeeNotFoundException;
import com.training.springlearn.exception.ResourceNotFoundException;
import com.training.springlearn.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    private EmployeeDTO toDto(Employee employee){
        return EmployeeDTO.builder().
                id(employee.getId())
                .name(employee.getName())
                .department(employee.getDepartment())
                .email(employee.getEmail())
                .salary(employee.getSalary())
                .build();
    }

    private Employee toEntity(EmployeeDTO employeeDTO){
        return Employee.builder()
                .id(employeeDTO.getId()).
                name(employeeDTO.getName())
                .email(employeeDTO.getEmail())
                .department(employeeDTO.getDepartment())
                .salary(employeeDTO.getSalary())
                .build();
    }

    @Override
    public EmployeeDTO addEmployee(EmployeeDTO employeeDTO) {
        System.out.println("IN CREATE EMP SERVICE IMPL");
        log.info(String.valueOf(employeeDTO));
        if(employeeRepository.existsByEmail(employeeDTO.getEmail())){
            throw new DuplicateEmailException("Email already in use! "+ employeeDTO.getEmail());
        }
        Employee saved = employeeRepository.save(toEntity(employeeDTO));
        System.out.println(saved);
        log.info("User created "+employeeDTO.getEmail());
        return toDto(saved);
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        Employee found = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee Not Found with id "+id));
        return toDto(found);
    }

    @Override
    public List<EmployeeDTO> getEmployees() {
        return employeeRepository.findTop6By().stream().map(this::toDto).toList();
    }

    @Override
    public Page<EmployeeDTO> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable).map(this::toDto);
    }

    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {

        Employee toUpdate = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found "));

        toUpdate.setName(dto.getName());
        toUpdate.setEmail(dto.getEmail());
        toUpdate.setDepartment(dto.getDepartment());
        toUpdate.setSalary(dto.getSalary());
        employeeRepository.save(toUpdate);

        return toDto(toUpdate);
    }

    @Override
    public void deleteEmployee(Long id) {

        if(!employeeRepository.existsById(id)){
            throw new EmployeeNotFoundException("Employee Not Found to delete!!");
        }

        employeeRepository.deleteById(id);
    }

    @Override
    public Page<EmployeeDTO> searchEmployees(String keyword, Pageable pageable) {
        System.out.println("Searching Hit!! "+ keyword+"\n"+pageable);

        return employeeRepository
                .findByNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(
                        keyword, keyword, pageable)
                .map(this::toDto);
    }
}
