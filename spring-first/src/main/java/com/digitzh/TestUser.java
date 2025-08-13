package com.digitzh;


import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestUser {
    Logger logger = LoggerFactory.getLogger(TestUser.class);
    @Test
    public void testUserObject(){
        // 1. 加载Spring配置文件，创建对象
        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");

        // 2. 获取创建的对象
        User user = (User)context.getBean("user");
        System.out.println(user);

        // 3. 使用对象
        user.add();

        // 4. 日志示例
        logger.info("success...");
    }
}
