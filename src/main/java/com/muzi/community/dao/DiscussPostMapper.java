package com.muzi.community.dao;

import com.muzi.community.entity.DiscussPost;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DiscussPostMapper {
    List<DiscussPost> selectDiscussPosts(int userId,int offset, int limit);
    //@Param注解用于参数起别名
    //如果参数只有一个参数,并且需要在<if>标签中使用,则必须加别名
    int selectDiscussPostRows(@Param("userId") int userId);
//    添加帖子
    int insertDiscussPost(DiscussPost discussPost);
//    查看帖子详情
       DiscussPost selectDiscussPostById(int id);
//       增加帖子
    int updateCommentCount(int id,int commentCount);




}
