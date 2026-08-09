package backend.controller;

import backend.entity.News;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.thread.ThreadUtil;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static backend.utils.Constant.*;

/**
 * back-end - FileController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@RestController
@RequestMapping("/Files")
public class FileController {
    private static final String filePath = System.getProperty("user.dir") + "/Files/avator/";


    @Value("${server.port:9090}")
    private String port;

    @Value("${ip:localhost}")
    private String ip;

    @RequestMapping("/imgUpload")
    public Map<String, Object> imgUpload(@RequestBody MultipartFile file) {
        synchronized (FileController.class) {
            ThreadUtil.sleep(1L);
        }
        Long timestamp = System.currentTimeMillis();
        String fileName = timestamp+"-"+file.getOriginalFilename();

        try {
            if (!FileUtil.isDirectory(newsImgPath)) {
                FileUtil.mkdir(newsImgPath);
            }
            // 文件存储形式：时间戳-文件名
            FileUtil.writeBytes(file.getBytes(), newsImgPath+fileName);  // ***/manager/files/1697438073596-avatar.png
            System.out.println(fileName + "--上传成功");

        } catch (Exception e) {
            System.err.println(fileName + "--文件上传失败");
        }

        Map map = new HashMap();
        map.put("http",newsImgHttpPath + fileName);

        return map;  //  http://localhost:8080/Files/Info/1697438073596-avatar.png
    }


    @RequestMapping("/detectUpload")
    public Map<String, Object> detectUpload(@RequestBody MultipartFile file) {
        synchronized (FileController.class) {
            ThreadUtil.sleep(1L);
        }
        String fileName = file.getOriginalFilename();
        String suffix = fileName.substring(fileName.lastIndexOf("."));
        String newFileName = "IMG" + suffix;
        Long timestamp = System.currentTimeMillis();

        String folderPath = detectImgPath+timestamp+"\\";
        File folder=new File(folderPath);
        if(!folder.exists()){		//如果 module文件夹不存在
            folder.mkdir();		//创建文件夹
        }

        try {
            // 文件存储形式：时间戳-文件名
            FileUtil.writeBytes(file.getBytes(), folderPath+newFileName);  // ***/manager/files/1697438073596-avatar.png
            System.out.println(newFileName + "--上传成功");

        } catch (Exception e) {
            System.err.println(newFileName + "--文件上传失败");
        }

        Map map = new HashMap();
        map.put("http",detectImgHttpPath+ timestamp+"/"+ newFileName);
        map.put("path", "Files/detectImg/"+timestamp);


        return map;  //  http://localhost:8080/Files/Info/1697438073596-avatar.png
    }

    @RequestMapping("/avatarUpload")
    public Map<String, Object> avatarUpload(@RequestBody MultipartFile file) {
        synchronized (FileController.class) {
            ThreadUtil.sleep(1L);
        }
        Long timestamp = System.currentTimeMillis();
        String fileName = timestamp+"-"+file.getOriginalFilename();

        try {
            // 文件存储形式：时间戳-文件名
            FileUtil.writeBytes(file.getBytes(), avatarPath+fileName);  // ...\avatar\1697438073596-avatar.png
            System.out.println(fileName + "--上传成功");

        } catch (Exception e) {
            System.err.println(fileName + "--文件上传失败");
        }

        Map map = new HashMap();
        map.put("http",avatarFilesHttpPath+ fileName);
        return map;  //  http://localhost:8080/Files/Info/1697438073596-avatar.png
    }
}
