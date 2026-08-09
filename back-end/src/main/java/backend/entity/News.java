package backend.entity;

import java.util.Date;

/**
 * back-end - Info
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class News {
    private int newsId;
    private String title;
    private String info;
    private String img_url;
    private String content;
    private int status; //1-未发布 2-已发布
    private int authorId;
    private Date create_time;
    private Date update_time;
    private Date publish_time;

    public int getNewsId() {
        return newsId;
    }

    public void setNewsId(int newsId) {
        this.newsId = newsId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String getImg_url() {
        return img_url;
    }

    public void setImg_url(String img_url) {
        this.img_url = img_url;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }


    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public Date getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Date create_time) {
        this.create_time = create_time;
    }

    public Date getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(Date update_time) {
        this.update_time = update_time;
    }

    public Date getPublish_time() {
        return publish_time;
    }

    public void setPublish_time(Date publish_time) {
        this.publish_time = publish_time;
    }

    @Override
    public String toString() {
        return "News{" +
                "newsId=" + newsId +
                ", title='" + title + '\'' +
                ", info='" + info + '\'' +
                ", img_url='" + img_url + '\'' +
                ", content='" + content + '\'' +
                ", status=" + status +
                ", authorId='" + authorId + '\'' +
                ", create_time=" + create_time +
                ", update_time=" + update_time +
                ", publish_time=" + publish_time +
                '}';
    }
}
