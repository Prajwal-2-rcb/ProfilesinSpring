package com.codesnippet.profilesinSpring;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DBConnection {

    @Value("${db.username}")
    String username;

    @Value("${db.password}")
    String password;

    @PostConstruct
    public void init()
    {
        System.out.println("DB connection init");
        System.out.println("username: " + username + " password: " + password);
    }
}
