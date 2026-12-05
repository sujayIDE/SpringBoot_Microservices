package in.ashokit.controller;


import in.ashokit.dto.Credentials;
import in.ashokit.dto.JwtResponse;
import in.ashokit.entity.Employee;
import in.ashokit.service.EmployeeService;
import in.ashokit.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeRestController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    EmployeeService service;

    @PostMapping(value = "/create")
    public Employee createEmployee(@RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }

    @GetMapping(value = "/employees")
    public List<Employee> getEmployees() {
        return service.fetchEmployees();
    }

    @PostMapping(value = "/auth/login")
    public ResponseEntity<JwtResponse> clientLogin(@RequestBody Credentials credentials) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(credentials.getUsername(), credentials.getPassword());
        authenticationManager.authenticate(authentication);

        String token = jwtUtil.generateToken(credentials.getUsername());

        JwtResponse  jwtResponse = new JwtResponse();
        jwtResponse.setUsername(credentials.getUsername());
        jwtResponse.setToken(token);

        return ResponseEntity.ok(jwtResponse);
    }


}
