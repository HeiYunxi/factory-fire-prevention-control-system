package backend.service.impl;

import backend.entity.Detect;
import backend.entity.Menu;
import backend.mapper.DetectMapper;
import backend.mapper.DeviceMapper;
import backend.service.IDetectService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * back-end - DetectServiceImpl
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
@Transactional
public class DetectServiceImpl implements IDetectService {
    @Autowired
    DetectMapper detectMapper;
    @Override
    public int saveDetect(Detect detect) {
        detect.setCreate_time(new Date());
        return detectMapper.saveDetect(detect);
    }

    @Override
    public PageInfo<Map> getDetectByHelperList(int currentPage, int pageSize, Map detectMap) {

        PageHelper.startPage(currentPage, pageSize);
        //分页查询
        List<Map> detectList = detectMapper.queryDetectList(detectMap);
        //得到分页的结果对象
        PageInfo<Map> detectPageInfo = new PageInfo<>(detectList);
        return detectPageInfo;
    }

    @Override
    public Map getDetectDetail(Detect detect) {
        return detectMapper.getDetectDetail(detect);
    }

    @Override
    public List<Map> getDetectMainList() {
        return detectMapper.getDetectMainList();
    }
}
