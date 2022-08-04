package com.muzi.community;

import com.muzi.community.dao.LoginTicketMapper;
import com.muzi.community.dao.MessageMapper;
import com.muzi.community.entity.LoginTicket;
import com.muzi.community.entity.Message;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

@SpringBootTest
public class MapperText {
    @Autowired
    private LoginTicketMapper loginTicketMapper;

    @Autowired
    private MessageMapper messageMapper;

    @Test
    public void testInsertLoginTicket(){
        LoginTicket loginTicket = new LoginTicket();
        loginTicket.setUserId(101);
        loginTicket.setTicket("abc");
        loginTicket.setStatus(0);
        loginTicket.setExpired(new Date(System.currentTimeMillis()+1000*60*10));
        loginTicketMapper.insertLoginTicket(loginTicket);
    }

    @Test
    public void testSelectLoginTicket(){
        LoginTicket abc = loginTicketMapper.selectTicket("abc");
        System.out.println(abc);
    }

    @Test
    public void testUpdateLoginTicket(){
        loginTicketMapper.updateStatus("abc", 1);
    }

    @Test void testSelectLetter(){
        List<Message> messages = messageMapper.selectConversations(111, 0, 20);
        for (Message message :messages){
            System.out.println(message);
        }

        System.out.println(messageMapper.selectConversationCount(111));

        messages = messageMapper.selectLetters("111_112", 0, 10);
        for (Message message :messages){
            System.out.println(message);
        }

        System.out.println(messageMapper.selectLetterCount("111_112"));

        System.out.println(messageMapper.selectLetterUnreadCount(131,"111_131"));

    }
}
