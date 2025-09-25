package com.mwu.maincode.fortest;

import com.mwu.maincode.pojo.entity.User;
import com.mwu.maincode.repository.UserRepository;
import com.mwu.maincode.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DefaultAdminInitializer implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;


    @Override
    public void run(String... args) {


        String userAccount = "admins";
        if (!userRepository.existsByUserAccount(userAccount)) {
            User user = new User();
            user.setUserAccount(userAccount);
            user.setUserPassword(userService.getEncryptPassword("123456789"));
            user.setUserRole("admin");
            userRepository.save(user);
        }
    }
    }

