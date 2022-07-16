package com.muzi.community;

import com.muzi.community.util.MailClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@SpringBootTest
public class MailText {
    @Autowired
    private MailClient mailClient;

    @Autowired
    private TemplateEngine templateEngine;

    @Test
    public void textTextMail(){
//        mailClient.sendMail("2252010028@qq.com", "text","123456");
//        mailClient.sendMail("185334690@qq.com", "text","liyao");
//        mailClient.sendMail("2477605562@qq.com", "text","123");
    }

    @Test
    public void htmlText(){
        Context context=new Context();
        context.setVariable("username","王雨");
        String content = templateEngine.process("/mail/demo", context);
        System.out.println(content);
//        mailClient.sendMail("2252010028@qq.com","Html",content);
//        mailClient.sendMail("2477605562@qq.com","Html",content);
    }
}
