package com.topideal.springdemo.aopDemo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.junit4.SpringRunner;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "classpath:applicationContext.xml")
public class AopTest {

    @Test
    public void test() {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Cal cal = context.getBean(Cal.class);
//        int result = cal.add(1, 2);
//        System.out.println("Result: " + result);
        try {
            int result = cal.div(3, 0);
            System.out.println("Result: " + result);
        }catch (ArithmeticException e) {
            System.out.println("Caught an exception in test: " + e.getMessage());
        }
    }

    @Autowired
    private Cal cal;

    @Test
    public void test1() {
        System.out.println("test1: " + cal.add(1, 2));
    }
}
