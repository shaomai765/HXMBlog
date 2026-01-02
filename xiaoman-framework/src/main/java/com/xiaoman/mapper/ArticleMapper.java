package com.xiaoman.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiaoman.domain.entity.Article;
//mapper接口：数据搬运 java对象<——>数据库对象
//entity食材（实体类）,mapper搬运,sevice加工（接口（菜单），实现类（具体实现））
public interface ArticleMapper extends BaseMapper<Article> {
}
