package com.topideal.springdemo.hibernateDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class HibernateDemo {
    public static void main(String[] args) {

        // Create an application builder and disable the web server
        SpringApplication app = new SpringApplication(HibernateDemo.class);
        app.setWebApplicationType(WebApplicationType.NONE);

        // Start the context and run your database code
        ConfigurableApplicationContext context = app.run(args);

        UserService userService = context.getBean(UserService.class);

        User user = new User();
        user.setId(1L);
        user.setName("John Doe");

//        UserService userService = new UserService();
        userService.saveUser(user);


        context.close();
    }
}
