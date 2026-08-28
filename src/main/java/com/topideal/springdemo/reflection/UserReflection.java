package com.topideal.springdemo.reflection;

import java.lang.reflect.Field;

public class UserReflection {
    public static void main(String[] args) {
        User user = new User();
        System.out.println("User name: " + user.getName());

        // reflection to change the name of the user
        try {
//            java.lang.reflect.Field field = User.class.getDeclaredField("name");
            Field field = User.class.getDeclaredField("name");
            field.setAccessible(true);
            field.set(user, "Jane Doe");
            System.out.println("User name after reflection: " + user.getName());
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
}
