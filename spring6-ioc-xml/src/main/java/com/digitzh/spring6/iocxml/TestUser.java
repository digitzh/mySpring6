package com.digitzh.spring6.iocxml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class TestUser {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");

        // 获取bean
        // 方法1：根据ID获取
        User user1 = (User)context.getBean("user");
        System.out.println("1. 根据id获取bean: "+user1);

        // 方法2：根据类型获取
        User user2 = (User)context.getBean(User.class);
        System.out.println("2. 根据类型获取bean: "+user2);
        // 如果有多个同类型bean，则无法正常获取

        // 方法3：根据id和类型获取
        User user3 = (User)context.getBean("user", User.class);
        System.out.println("3. 根据id+类型获取bean: "+user3);

        // 方法4：根据接口类型获取
        User user4 = (User)context.getBean(UserI.class);
        System.out.println("4. 根据id+类型获取bean: "+user4);
        // 如果接口有多个实现类，则无法正常获取

    }
}
