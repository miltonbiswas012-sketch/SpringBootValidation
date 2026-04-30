package org.validationdemo.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.validationdemo.dto.*;
import org.validationdemo.entity.LoginEntity;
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

        LoginEntity customer = (LoginEntity) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(customer);

        return new LoginResponseDto(token, customer.getId());
    }

    public SignupResponseDto signup(SignUpRequestDto signupRequestDto) throws Exception {

        LoginEntity customer2 = customerRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if(Objects.nonNull(customer2)){
            throw new Exception("Customer already exists");
        }

        LoginEntity logintable = new LoginEntity();

        logintable.setUsername(signupRequestDto.getUsername());
        logintable.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        logintable.setEmail(signupRequestDto.getEmail());

        LoginEntity loginTableResponse = customerRepository.save(logintable);

        SignupResponseDto signupResponseDto = SignupResponseDto.builder()
                .id(loginTableResponse.getId())
                .username(loginTableResponse.getUsername())
                .build();

        return signupResponseDto;
    }
}
