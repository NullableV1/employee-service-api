package com.example.demo.services;

import com.example.demo.config.JwtHelper;
import com.example.demo.dtos.LoginRequest;
import com.example.demo.dtos.SignUpRequest;
import com.example.demo.models.Employee;
import com.example.demo.models.UserAccount;
import com.example.demo.repos.EmployeeRepo;
import com.example.demo.repos.UserAccountRepo;
import com.example.demo.shared.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class AuthService {
    @Autowired
    private UserAccountRepo userAccountRepo;
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtHelper jwtHelper;

    public void signup(SignUpRequest signUpRequest) {
        UserAccount account = new UserAccount();
        Employee employee = employeeRepo.findById(signUpRequest.employeeId())
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Employee with id " + signUpRequest.employeeId() + " Not Found"
                ));
        account.setUsername(signUpRequest.username());
        account.setPassword(passwordEncoder.encode(signUpRequest.password()));
        account.setEmployee(employee);

        userAccountRepo.save(account);
    }

    public String login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password())
        );
        UserAccount userAccount = userAccountRepo.findOneByUsername(loginRequest.username())
                .orElseThrow(() -> CustomResponseException.BadCredentials("Bad Credentials"));
        HashMap<String, Object> claims = new HashMap<>();
        claims.put("userId", userAccount.getId());
        return jwtHelper.generateToken(claims, userAccount);
    }
}
