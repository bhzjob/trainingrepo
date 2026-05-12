package com.training.springlearn.controller;


import com.training.springlearn.dto.AuthResponse;
import com.training.springlearn.dto.EmployeeDTO;
import com.training.springlearn.dto.AuthRequest;
import com.training.springlearn.service.EmployeeService;
import com.training.springlearn.config.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:5173")

public class EmployeeController {


    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtService jwtService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<EmployeeDTO> addEmployee(@Valid @RequestBody EmployeeDTO employeeDetails){
        System.out.println("CONTROLLER FOR CREATE HIT!!");
        System.out.println(employeeService.getClass());
        return new ResponseEntity<>(employeeService.addEmployee(employeeDetails), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id){
        System.out.println("CONTROLLER FOR GET BY ID HIT");
        return new ResponseEntity<>(employeeService.getEmployeeById(id) , HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getEmployees(){
        System.out.println("Home page populating data fetched!");
        return new ResponseEntity<>(employeeService.getEmployees(), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<Page<EmployeeDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page,size,sort);

        return new ResponseEntity<>(employeeService.getAllEmployees(pageable), HttpStatus.OK);

    }

    @GetMapping("/search")
    public ResponseEntity<Page<EmployeeDTO>> search(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
            ){

        Pageable pageable = PageRequest.of(page,size);

        return new ResponseEntity<>(employeeService.searchEmployees(keyword, pageable), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> update(@PathVariable Long id,@Valid @RequestBody EmployeeDTO employeeDTO){
        System.out.println(employeeDTO);
        return ResponseEntity.ok(employeeService.updateEmployee(id, employeeDTO));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully!");
    }

    @PostMapping("/auth/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        System.out.println("Login attempt with username: " + request.getUsername());
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );
            System.out.println("Authentication successful");
        } catch (Exception e) {
            System.out.println("Authentication failed: " + e.getMessage());
            throw e;
        }

        UserDetails user =
                userDetailsService.loadUserByUsername(request.getUsername());
        System.out.println("UserDetails loaded: " + user);

        System.out.println("About to call generateToken");
        String token =  jwtService.generateToken(user);
        String username = user.getUsername();
        String role = user.getAuthorities().stream()
                .findFirst().get().getAuthority();
        System.out.println(new AuthResponse(token,username,role));
        return new AuthResponse(token,username,role);
    }

}
