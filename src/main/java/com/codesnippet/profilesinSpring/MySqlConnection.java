package com.codesnippet.profilesinSpring;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class MySqlConnection {

    @Value("${db.username}")
    String username;

    @Value("${db.password}")
    String password;

    @PostConstruct
    public void init()
    {
        System.out.println("MySqlConnection Instantiated");
        System.out.println("MySqlConnection username: " + username + " password: " + password);
    }
}
