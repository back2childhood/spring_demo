package com.topideal.springdemo.xmlBean;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class HappyComponent {

    String name;
    HappyMachine happyMachine;

    public void doWork(){
        System.out.println("我每天愉快的工作(#^.^#)");
    }

    public void init(){
        System.out.println("HappyComponent init");
    }
    public void destroy(){
        System.out.println("HappyComponent destroy");
    }
}