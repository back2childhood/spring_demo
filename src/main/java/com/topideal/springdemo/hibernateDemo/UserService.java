package com.topideal.springdemo.hibernateDemo;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

//    @Transactional
    public User saveUser(User user) {

        return userRepository.save(user);
    }

    @Transactional
    public User updateUser() {

        User user = new User();
        user.setId(5L);
        user.setName("John Doe");
        userRepository.save(user);

        int i = 1/0;

        user.setName("Jane Doe");
        return userRepository.save(user);
    }

    public Optional<User> getUserById(Long id) {
        return Optional.ofNullable(userRepository.findById(id).orElse(null));
    }
}
