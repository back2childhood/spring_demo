package com.topideal.springdemo.xmlBean;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class HappyComponentTest {

    @Test
    public void testDoWork() {
        HappyComponent happyComponent = new HappyComponent();
        happyComponent.doWork();

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        HappyComponent happyComponent1 = (HappyComponent) context.getBean("HappyComponent");
        happyComponent1.doWork();


        HappyComponent happyComponent2 = (HappyComponent) context.getBean("HappyComponent");
        happyComponent2.setName("HappyComponent2");

        System.out.println(happyComponent1.getName());
        System.out.println(happyComponent2.getName());
        System.out.println(happyComponent1.getHappyMachine().getName());

        System.out.println(context.isPrototype("HappyComponent"));

        context.close();
//        happyComponent.
    }

}
