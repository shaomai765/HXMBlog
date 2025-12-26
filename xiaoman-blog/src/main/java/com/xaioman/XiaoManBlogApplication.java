package com.xaioman;

import org.springframework.boot.SpringApplication;//启动类
import org.springframework.boot.autoconfigure.SpringBootApplication;//导入注解

@SpringBootApplication
public class XiaoManBlogApplication {//启动类
    public static void main(String[] args) {
        SpringApplication.run(XiaoManBlogApplication.class,args);//run方法，使用类启动
    }
}

//接口：查询文章列表，用mybatsi_plus进行数据库查询。实体类