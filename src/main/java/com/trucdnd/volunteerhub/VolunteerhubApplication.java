package com.trucdnd.volunteerhub;

import com.trucdnd.volunteerhub.security.JwtTokenProvider;
import com.trucdnd.volunteerhub.user.UserService;
import com.trucdnd.volunteerhub.user.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class VolunteerhubApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(VolunteerhubApplication.class, args);
        JwtTokenProvider provider = context.getBean(JwtTokenProvider.class);
        System.out.println(provider.getJwtSecret());

	}

}
