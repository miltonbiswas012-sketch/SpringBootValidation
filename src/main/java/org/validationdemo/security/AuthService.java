package org.validationdemo.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.validationdemo.dto.*;
import org.validationdemo.repository.CustomerRepository;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthUtil authUtil;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword()));

        Customer customer = (Customer) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(customer);

        return new LoginResponseDto(token, customer.getId());
    }

    public SignupResponseDto signup(SignUpRequestDto signupRequestDto) throws Exception {

        Customer customer2 = customerRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if(Objects.nonNull(customer2)){
            throw new Exception("Customer already exists");
        }

        Customer customer1 = new Customer();

        customer1.setUsername(signupRequestDto.getUsername());
        customer1.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        customer1.setEmail(signupRequestDto.getEmail());

        Customer customer = customerRepository.save(customer1);

        SignupResponseDto signupResponseDto = SignupResponseDto.builder()
                .id(customer.getId())
                .username(customer.getUsername())
                .build();

        return signupResponseDto;
    }
}
