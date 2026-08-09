package backend.controller;

import backend.entity.Area;
import backend.entity.News;
import backend.entity.User;
import backend.service.INewsService;
import backend.service.IRoleService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static backend.utils.Constant.MANAGER;
import static backend.utils.Constant.NEWS_AUTHOR;

/**
 * back-end - InfoController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Controller
@RequestMapping(value ="news")
public class NewsController {

    @Autowired
    INewsService iNewsService;

    @Autowired
    IRoleService iRoleService;

    @RequestMapping(value = "/saveNewsInfo")
    @ResponseBody
    public Map<String, Object> saveNewsInfo(@RequestBody News news) {
        if (null != news) {
            if (null != news.getTitle() && !"".equals(news.getTitle()) && !"".equals(news.getAuthorId())) {
                int flag = iNewsService.saveNewsInfo(news);
                if(flag != 0) {
                    int newsId= iNewsService.selectLastId(news);
                    System.out.println("newsId="+newsId);
                    Map<String, Object> map = new HashMap<String, Object>();
                    map.put("newsId", newsId);
                    map.put("data", flag);
                    return map;
                }else{
                    return null;
                }
            } else {
                return null;
            }
        }
        return null;
    }
    @RequestMapping(value = "/saveImgUrl")
    @ResponseBody
    public Map<String, Object> saveImgUrl(@RequestBody News news) {
        System.out.println(news.toString());
        if (null != news) {
            if (null != String.valueOf(news.getNewsId()) && !"".equals(String.valueOf(news.getNewsId()))
                    && null != news.getImg_url() && !"".equals(news.getImg_url())) {
                int flag = iNewsService.saveImgUrl(news);

                Map<String, Object> map = new HashMap<String, Object>();
                map.put("data", flag);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }

    @RequestMapping(value = "/getNewsList")
    @ResponseBody
    public Map<String, Object> getNewsList(@RequestBody Map<String, Object> map) {


        Map<String, Object> res = new HashMap<>();

        int pageNum = map.get("pageNum").toString() == null ? 0 : Integer.parseInt(map.get("pageNum").toString());
        int pageSize = map.get("pageSize").toString() == null ? 0 : Integer.parseInt(map.get("pageSize").toString());
        String title = map.get("title").toString() == null ? "" : map.get("title").toString();
        int userId = map.get("userId").toString() == null ? 0 : Integer.parseInt(map.get("userId").toString());
        String authorName = map.get("authorName").toString() == null ? "" : map.get("authorName").toString(); //authorName


        System.out.println(pageNum);
        System.out.println(pageSize);
        System.out.println(title);
        System.out.println(userId);

        //根据userId判断用户角色 管理员->浏览所有 发布者->浏览本人发布
        int roleId = iRoleService.getRoleByUserId(userId);

        System.out.println(roleId);

        News news = new News();
        news.setTitle(title);

        if (roleId == MANAGER) {
            news.setAuthorId(-1); //roleId -> 0 遍历所有
        } else if (roleId == NEWS_AUTHOR) {
            news.setAuthorId(userId);
        }
        //下层传递，分页查询
        PageInfo<Map> newsPageInfo = iNewsService.getNewsByHelperList(pageNum, pageSize, news, authorName);
        List<Map> pageList = newsPageInfo.getList();
        res.put("roleId", roleId);
        res.put("data", pageList);
        res.put("total", newsPageInfo.getTotal());
        return res;
    }

    /**
     * getNewsDetail 获取新闻详情信息
     * @param news
     * @return
     */
    @RequestMapping(value = "/getNewsDetail")
    @ResponseBody
    public Map<String, Object> getNewsDetail(@RequestBody News news) {
        if (null != news) {
            if (null != String.valueOf(news.getNewsId()) && !"".equals(String.valueOf(news.getNewsId()))) {
                List<Map> newsDetail = iNewsService.detail(news);
                Map<String, Object> map = new HashMap<>();
                map.put("data", newsDetail);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }

    @RequestMapping(value = "/updateNewsInfo")
    @ResponseBody
    public Map<String, Object> updateNewsInfo(@RequestBody News news) {
        System.out.println(news.toString());
        if (null != news) {
            if (!"".equals(news.getAuthorId()) && null != String.valueOf(news.getNewsId()) && !"".equals(String.valueOf(news.getNewsId()))) {
                int flag = iNewsService.updateNewsInfo(news);

                Map<String, Object> map = new HashMap<String, Object>();
                map.put("data", flag);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }
    @RequestMapping(value = "/delete")
    @ResponseBody
    public Map<String, Object> deleteNews(@RequestBody News news) {
        if (null != news) {
            if (null != String.valueOf(news.getNewsId()) &&!"".equals(String.valueOf(news.getNewsId()))) {
                int flag = iNewsService.deleteNews(news);
                Map<String, Object> map = new HashMap<>();
                map.put("data", flag);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }
    @RequestMapping(value = "/publishNews")
    @ResponseBody
    public Map<String, Object> publishNews(@RequestBody News news) {
        System.out.println(news.toString());
        if (null != news) {
            if (null != String.valueOf(news.getNewsId()) && !"".equals(String.valueOf(news.getNewsId()))) {
                int flag = iNewsService.publishNews(news);

                Map<String, Object> map = new HashMap<String, Object>();
                map.put("data", flag);

                System.out.println("发布成功");
                return map;
            } else {
                return null;
            }
        }
        return null;
    }

    @RequestMapping(value = "/getMainNewsList")
    @ResponseBody
    public Map<String, Object> getMainNewsList() {

        //下层传递，分页查询
        List<Map> mainNewsList = iNewsService.getMainNewsList();
        Map<String, Object> res = new HashMap<String, Object>();
        res.put("data", mainNewsList);
        return res;
    }

    @RequestMapping(value = "/loadMainNewsList")
    @ResponseBody
    public Map<String, Object> loadMainNewsList(@RequestBody Map<String, Object> map) {
        int offset = map.get("data").toString() == null ? 0 : Integer.parseInt(map.get("data").toString());

        System.out.println(offset);
        System.out.println("test");

        List<Map> mainNewsList = iNewsService.loadMainNewsList(offset);
        Map<String, Object> res = new HashMap<String, Object>();
        res.put("data", mainNewsList);
        return res;
    }

}
