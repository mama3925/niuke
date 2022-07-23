package com.muzi.community.util;

import com.muzi.community.entity.User;
import org.springframework.stereotype.Component;

//解决并发线程安全问题,将当前登录用户封装到HostHolder中
@Component
public class HostHolder {
    private ThreadLocal<User> users=new ThreadLocal<>();
    public void setUser(User user){
        users.set(user);
    }
    public User getUser(){
        return users.get();
    }
    public void clean(){
        users.remove();
    }
}
