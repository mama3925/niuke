package com.muzi.community.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//检查用户登录状态
//防止用户通过网址访问私有页面
//Target注解定义该注解可用于方法之上(有注解就拦截,没有注解就不拦截)
@Target(ElementType.METHOD)
//Retention注解表示该注解在程序运行时运行
@Retention(RetentionPolicy.RUNTIME)
public @interface LoginRequired {
}
