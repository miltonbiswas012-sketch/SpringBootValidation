package org.validationdemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.validationdemo.dto.*;
import org.validationdemo.exception.UserNotFoundException;
import org.validationdemo.repository.UserRepository;

import java.io.FileReader;
import java.util.List;
import java.util.Objects;

@Service
public class UserService {

    @Autowired
    private WebClient webClient;
    @Autowired
    private UserRepository repository;

    public User saveUser(UserRequest userRequest) {
        User user = User.
                build(0, userRequest.getName(), userRequest.getEmail(),
                        userRequest.getMobile(), userRequest.getGender(), userRequest.getAge(), userRequest.getNationality());
        return repository.save(user);
    }

    public User getUserById(int userId) throws UserNotFoundException {
        User user = repository.findByUserId(userId);

        if(Objects.isNull(user)){
            throw new UserNotFoundException("User not found for id: "+ userId);
        }
        return user;
    }

    public User getUserByName(String name, String email) throws UserNotFoundException {
        User user = repository.findByUserName(name, email);

        if(Objects.isNull(user)){
            throw new UserNotFoundException("User not found for id: "+ name);
        }
        return user;
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public UserOrder getUserOderByOrderId(int orderId) throws UserNotFoundException {

        User user = new User();
        user.setUserId(1);
        user.setName("Ray");
        user.setAge(27);
        user.setGender("Male");
        user.setMobile("9876543213");
        user.setEmail("rao@gmail.com");
        user.setNationality("Indian");

        UserOrder userOrder = new UserOrder();
        userOrder.setUserId(1);
        userOrder.setName("Lucy");
        userOrder.setEmail("lucy@gmail.com");

        OrderRequest orderRequest11 = new OrderRequest(400, "Book", "2000");

        OrderRequest orderRequest = webClient.get()
                .uri("/orderdetails/" + orderId)
                .retrieve()
                .bodyToMono(OrderRequest.class)
                .block();

        OrderRequest orderRequest1 = webClient.post()
                .uri("/addorder")
                .bodyValue(orderRequest11)
                .retrieve()
                .bodyToMono(OrderRequest.class)
                .block();

        userOrder.setOrder(orderRequest11);


        if(Objects.isNull(user)){
            throw new UserNotFoundException("User not found for id: "+ user.getUserId());
        }
        return userOrder;
    }
}
