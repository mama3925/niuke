package com.muzi.community;

import com.muzi.community.dao.DiscussPostMapper;
import com.muzi.community.dao.UserMapper;
import com.muzi.community.entity.DiscussPost;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class NiukeApplicationTests {

    @Autowired
    private UserMapper userDao;

    @Autowired
    private DiscussPostMapper discussPostDao;
    @Test
    void contextLoads() {
        System.out.println(userDao.selectById(101));
        System.out.println(userDao.selectByName("张三"));
    }

    @Test
    public void testSelectPosts(){
        List<DiscussPost> list = discussPostDao.selectDiscussPosts(0,0,10);
        for(DiscussPost post : list){
            System.out.println(post);
        }
    }

    @Test
    public void testSelectCount(){
        int i = discussPostDao.selectDiscussPostRows(0);
        System.out.println(i);
    }

}
