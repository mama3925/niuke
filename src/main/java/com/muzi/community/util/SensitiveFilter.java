package com.muzi.community.util;

import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

@Component
public class SensitiveFilter {

    private static final Logger logger = LoggerFactory.getLogger(SensitiveFilter.class);

    //    替换符号
    private static final String REPLACEMENT = "***";

    //    初始化根节点
    TrieNode rootNode = new TrieNode();

    @PostConstruct
    public void init() {

        try (
                InputStream is = this.getClass().getClassLoader().getResourceAsStream("sensitive-words.txt");
//                将字节流转换为字符流
//                因为字符流不好操作,我们再将字符流转换为缓冲流进行操作
                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        ) {
            String keyword;
//                判断有没有读取到数据,如果读取到数据,将读取的数据添加到前缀树中
            while ((keyword = reader.readLine()) != null) {
//                    添加到前缀树
                this.addKeyword(keyword);
            }
        } catch (IOException e) {
            logger.error("加载敏感词失败：" + e.getMessage());
        }
    }

    /**
     *
     * 过滤敏感词
     *
     * @param text 待过滤文本
     * @return 过滤后文本
     */
    public String filter(String text){
        if(StringUtils.isBlank(text)){
            return null;
        }
//        指针一,指向根节点指针
        TrieNode tempNode=rootNode;
//        指针二,指向开始指针
        int begin=0;
//        指针三,来回摆动指针
        int position=0;
//        结果
        StringBuffer sb=new StringBuffer();
        while(position<text.length()){
            char c = text.charAt(position);
//            跳过字符
            if(isSymbol(c)){
//                若指针一处于根结点处,让此符号计入结果,让指针二向下走一步
                if(tempNode==rootNode){
                    sb.append(c);
                    begin++;
                }
//                无论符号在开始还是中间,指针三都向下走一步
                position++;
                continue;
            }
//            检查下一个节点
            tempNode  = tempNode.getSubNode(c);
            if(tempNode==null){
//                以begin开头的不是敏感词
                sb.append(text.charAt(begin));
//            进入下一位置
                position=++begin;
//            重新指向根节点
                tempNode=rootNode;
            }else if(tempNode.getKeywordEnd()){
//                发现敏感词将begin~position之间的字符串替换掉
                    sb.append(REPLACEMENT);
//                    进入下一位置
                begin=++position;
//                重新指向根节点
                tempNode=rootNode;
            }else{
//                检查下一字符
                position++;
            }
        }
//        将最后一批字符计入
        sb.append(text.substring(begin));
        return sb.toString();
    }

//    判断是否为字符
    private Boolean isSymbol(Character c){
//        0x2E80~0x9FFF属于东亚文字范围
//        属于特殊字符返回true
        return !CharUtils.isAsciiAlphanumeric(c)&&(c<0x2E80||c>0x9FFF);
    }

    //    将一个敏感词添加到前缀树中去
    private void addKeyword(String keyword) {
        TrieNode tempNode=rootNode;
        for(int i=0;i<keyword.length();i++){
            char c=keyword.charAt(i);
//            获取字节点
            TrieNode subNode = tempNode.getSubNode(c);
            if(subNode==null){
                subNode = new TrieNode();
                tempNode.addSubNode(c,subNode);
            }
//            如果不为空,将临时节点指向子节点,进入下一轮循环
            tempNode=subNode;
//            设置结束标志
            if(i==keyword.length()-1){
                tempNode.setKeywordEnd(true);
            }
        }

    }

    //前缀树
    private class TrieNode {
        //关键字结束标识
        private Boolean isKeywordEnd = false;

        //子节点(key是下级字符,值是下级节点)
        private Map<Character, TrieNode> subNodes = new HashMap<>();

        public Boolean getKeywordEnd() {
            return isKeywordEnd;
        }

        public void setKeywordEnd(Boolean keywordEnd) {
            isKeywordEnd = keywordEnd;
        }

        //添加子节点
        public void addSubNode(Character c, TrieNode node) {
            subNodes.put(c, node);
        }

        //获取子节点
        public TrieNode getSubNode(Character c) {
            return subNodes.get(c);
        }

    }
}
