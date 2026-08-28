package com.topideal.springdemo.aopDemo;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.lang.reflect.Modifier;
import java.util.Arrays;

@Aspect
@Component
public class LogAspect {

    @Before("execution(* com.topideal.springdemo.aopDemo.*.*(..))")
    public void printLogBefore(JoinPoint joinPoint) {
        // 通过JoinPoint对象获取目标方法签名对象
        Signature signature = joinPoint.getSignature();
        // 通过方法的签名对象获取目标方法的详细信息
        String name = signature.getName();
        String modifier = Modifier.toString(signature.getModifiers());
        String declaringTypeName = signature.getDeclaringTypeName();
        // 通过JoinPoint对象获取外界调用目标方法时传入的实参列表
        Object[] args = joinPoint.getArgs();

        System.out.println("[AOP前置通知] 方法名：" + name + "，返回修饰符：" + modifier + "，声明类型的完全限定名称：" + declaringTypeName + "，方法参数：" + Arrays.asList(args));
    }

    @AfterReturning("execution(* com.topideal.springdemo.aopDemo.*.*(..))")
    public void logAfterReturning() {
        System.out.println("Method returned");
    }

    @AfterThrowing("execution(* com.topideal.springdemo.aopDemo.*.*(..))")
    public void logAfterThrowing() {
        System.out.println("Method threw an exception");
    }

    @After("execution(* com.topideal.springdemo.aopDemo.*.*(..))")
    public void logAfter() {
        System.out.println("Method finished");
    }
}
