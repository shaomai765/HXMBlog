package com.xiaoman.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiaoman.domain.entity.Article;
import com.xiaoman.mapper.ArticleMapper;
import com.xiaoman.service.ArticleService;
import org.springframework.stereotype.Service;

//实现类：具体实现
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {
}
