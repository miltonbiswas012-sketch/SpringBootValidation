package org.validationdemo.controller;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.validationdemo.dto.*;
import org.validationdemo.entity.LoginEntity;
import org.validationdemo.exception.UserNotFoundException;
import org.validationdemo.service.CustomerService;
import org.validationdemo.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/v1/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private CustomerService customerService;

    @PostMapping("/adduser")
    public ResponseEntity<User> addUser(@RequestBody @Valid UserRequest userRequest) {

        User customerInfoResponse = userService.saveUser(userRequest);
        return new ResponseEntity<>(customerInfoResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) throws UserNotFoundException {
        return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK);
    }

    @GetMapping("/userbyname/{name}/{email}")
    public ResponseEntity<User> getUserByName(@PathVariable String name, @PathVariable String email) throws UserNotFoundException {
        return new ResponseEntity<>(userService.getUserByName(name, email), HttpStatus.OK);
    }

    @GetMapping("/findusers")
    public ResponseEntity<List<User>> getAllUsers(@RequestBody @Valid UserSpecificRequest userSpecificRequest) throws UserNotFoundException {
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }

    @GetMapping("/userorder/{id}")
    public ResponseEntity<UserOrder> getUserOderByOrderId(@PathVariable("id") int orderId)  {
        try {
            return new ResponseEntity<>(userService.getUserOderByOrderId(orderId), HttpStatus.OK);
        } catch (UserNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    // using JWT token

    @GetMapping("/{name}")
    public ResponseEntity<LoginEntity> signup(@PathVariable("name") String userName) throws Exception {
        return ResponseEntity.ok(customerService.getCustomer(userName));
    }

}
