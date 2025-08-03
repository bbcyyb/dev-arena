package com.example.devarean.service.implementation;

import com.example.devarean.pojo.User;
import com.example.devarean.pojo.dto.UserDto;
import com.example.devarean.repository.UserRepository;
import com.example.devarean.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public void add(UserDto user) {
        User userPojo = new User();
        BeanUtils.copyProperties(user,userPojo);

        // call db repo
        userRepository.save(userPojo);
    }
}
