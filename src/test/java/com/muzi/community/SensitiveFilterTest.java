package com.muzi.community;

import com.muzi.community.util.SensitiveFilter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SensitiveFilterTest {
    @Autowired
    private SensitiveFilter sensitiveFilter;
    @Test
    public void testFilter(){
        String text="这里可以赌博,可以嫖娼,可以吸毒,可以开票,哈哈哈！";
        text = sensitiveFilter.filter(text);
        System.out.println(text);
        text="这里可以赌博,可以嫖娼,可以吸,//毒";
        text = sensitiveFilter.filter(text);
        System.out.println(text);
    }
}
