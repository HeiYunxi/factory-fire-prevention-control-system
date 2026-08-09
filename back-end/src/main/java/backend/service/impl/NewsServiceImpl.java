package backend.service.impl;

import backend.entity.News;
import backend.mapper.NewsMapper;
import backend.service.INewsService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * back-end - InfoServiceImpl
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
@Transactional
public class NewsServiceImpl implements INewsService {
    @Autowired
    NewsMapper newsMapper;

    @Override
    public int saveNewsInfo(News news) {

        news.setCreate_time(new Date());
        news.setUpdate_time(new Date());

        return newsMapper.saveNewsInfo(news);
    }

    @Override
    public int deleteNews(News news) {
        return newsMapper.deleteNews(news);
    }

    @Override
    public int selectLastId(News news) {
        return newsMapper.selectLastId(news);
    }

    @Override
    public int saveImgUrl(News news) {
        return newsMapper.saveImgUrl(news);
    }
    @Override
    public PageInfo getNewsByHelperList(int currentPage, int pageSize, News news, String authorName) {
        int flag = news.getAuthorId();
        PageHelper.startPage(currentPage, pageSize);

        if (flag == -1) {
            //Manager 遍历所有
            List<Map> newsList = newsMapper.queryNewsListManager(news,authorName);
            PageInfo<Map> newsPageInfo = new PageInfo<>(newsList);
            return newsPageInfo;
        }else{
            //author 遍历当前RoleId的条目
            List<Map> newsList = newsMapper.queryNewsListAuthor(news);
            PageInfo<Map> newsPageInfo = new PageInfo<>(newsList);
            return newsPageInfo;
        }
    }

    @Override
    public List<Map> detail(News news) {
        return newsMapper.detail(news);
    }

    @Override
    public int updateNewsInfo(News news) {
        news.setUpdate_time(new Date());
        return newsMapper.updateNewsInfo(news);
    }

    @Override
    public int publishNews(News news) {
        news.setStatus(1); //status 1 发布
        news.setPublish_time(new Date());
        news.setUpdate_time(new Date());
        return newsMapper.updateNewsInfo(news);
    }

    @Override
    public List<Map> getMainNewsList() {
        return newsMapper.getMainNewsList();
    }

    @Override
    public List<Map> loadMainNewsList(int offset) {
        return newsMapper.loadMainNewsList(offset);
    }
}
