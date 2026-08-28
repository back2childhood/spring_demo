package com.topideal.springdemo.xmlBean;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AutoWiredTest {

    @Test
    public void testAutoWired() {
       ClassPathXmlApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
         DemoController demoController = (DemoController) applicationContext.getBean("DemoController");

        DemoController demoController2 = (DemoController) applicationContext.getBean("DemoController");

        demoController.doController();
        demoController2.doController();

        applicationContext.close();
    }
}
