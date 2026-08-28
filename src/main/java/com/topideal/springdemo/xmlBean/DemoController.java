package com.topideal.springdemo.xmlBean;

public class DemoController {

    private DemoService demoService;

    public void setDemoService(DemoService demoService) {
        this.demoService = demoService;
    }

    public void doController(){
        System.out.println("我每天愉快的控制(#^.^#)");
        demoService.doService();
    }
}
