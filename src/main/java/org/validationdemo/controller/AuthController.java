package org.validationdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.validationdemo.dto.*;
import org.validationdemo.security.AuthService;
import org.validationdemo.service.CustomerService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private CustomerService customerService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignUpRequestDto signupRequestDto) throws Exception {
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }

/*    @GetMapping("/{name}")
    public ResponseEntity<Customer> signup(@PathVariable("name") String userName) throws Exception {
        return ResponseEntity.ok(customerService.getCustomer(userName));
    }*/
}
