package org.validationdemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.validationdemo.entity.LoginEntity;
import org.validationdemo.exception.UserNotFoundException;
import org.validationdemo.repository.CustomerRepository;

import java.util.Objects;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public LoginEntity getCustomer(String username) throws UserNotFoundException {
        LoginEntity customer = customerRepository.findByUsername(username).orElse(null);

        if(Objects.isNull(customer)){
            throw  new UserNotFoundException("Customer not found");
        }
        return customer;
    }
}
