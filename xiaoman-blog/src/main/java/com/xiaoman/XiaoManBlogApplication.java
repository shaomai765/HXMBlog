package com.xiaoman;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;//启动
import org.springframework.boot.autoconfigure.SpringBootApplication;//自动配置

@SpringBootApplication//自动配置
@MapperScan("com.xiaoman.mapper")

public class XiaoManBlogApplication {
    public static void main(String[] args) {//主函数
        SpringApplication.run(XiaoManBlogApplication.class,args);//从XiaoManBlogApplication类开始启动，带参数args
    }
}

//接口：查询文章列表，用mybatsi_plus进行数据库查询。实体类