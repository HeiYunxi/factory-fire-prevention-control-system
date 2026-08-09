package backend.service;

import backend.entity.News;
import backend.entity.User;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * back-end - IInfoService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface INewsService {
    int saveNewsInfo(News news);
    int deleteNews(News news);
    int selectLastId(News news);
    int saveImgUrl (News news);
    PageInfo getNewsByHelperList(int currentPage, int pageSize,News news,String authorName);
    List<Map> detail(News news);
    int updateNewsInfo(News news);
    int publishNews(News news);
    List<Map> getMainNewsList();
    List<Map>  loadMainNewsList(int offset);

}
