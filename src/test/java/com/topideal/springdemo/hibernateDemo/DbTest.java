package com.topideal.springdemo.hibernateDemo;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;


@ExtendWith(SpringExtension.class)
@ContextConfiguration("classpath:applicationContext.xml")
public class DbTest {

    @Autowired
    private UserService userService;

    @Test
    public void test() {
//        UserService userService = new UserService();
        userService.updateUser();
    }
}
