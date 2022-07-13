package com.muzi.community.service;

import com.muzi.community.dao.UserMapper;
import com.muzi.community.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    public User findUserById(int userId){
        return userMapper.selectById(userId);
    }
}
