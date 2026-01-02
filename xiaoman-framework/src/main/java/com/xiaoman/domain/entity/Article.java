//实体类，连接数据库，easycode，mybatis 翻译搬运
package com.xiaoman.domain.entity;

import java.util.Date;//日期

import java.io.Serializable;//没用到

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;//全参构造方法，测试
import lombok.NoArgsConstructor;//无参构造方法
import lombok.Data;//标配方法，

/**
 * 文章表(Article)表实体类
 *
 * @author makejava
 * @since 2025-12-29 17:59:25
 */
@SuppressWarnings("serial")
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("sg_article")
public class Article {
//设置主键@id,@自增..
    @TableId
    private Long id;//长整型
//标题
    private String title;
//文章内容
    private String content;
//文章摘要
    private String summary;
//所属分类id
    private Long categoryId;
//缩略图
    private String thumbnail;
//是否置顶（0否，1是）
    private String isTop;
//状态（0已发布，1草稿）
    private String status;
//访问量
    private Long viewCount;
//是否允许评论 1是，0否
    private String isComment;

    private Long createBy;

    private Date createTime;

    private Long updateBy;

    private Date updateTime;
//删除标志（0代表未删除，1代表已删除）
    private Integer delFlag;




}

