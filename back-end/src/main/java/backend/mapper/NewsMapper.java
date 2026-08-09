package backend.mapper;

import backend.entity.News;
import backend.entity.User;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * back-end - NewsMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component
public interface NewsMapper {
    int saveNewsInfo(News news);
    int deleteNews(News news);
    int selectLastId(News news);
    int saveImgUrl(News news);
    int saveAttachmentUrl(News news);
    List<Map> queryNewsListManager(@Param("news")News news, @Param("authorName")String authorName);
    List<Map> queryNewsListAuthor(News news);
    List<Map> detail(News news);
    int updateNewsInfo(News news);
    List<Map>  getMainNewsList();
    List<Map>   loadMainNewsList(int offset);
}
