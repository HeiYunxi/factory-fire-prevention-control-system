package backend.service;

import backend.entity.Check;
import backend.entity.Detect;
import backend.entity.Menu;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * back-end - IDetectService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface IDetectService {
    int saveDetect(Detect detect);
    PageInfo<Map>  getDetectByHelperList(int currentPage, int pageSize, Map detectMap);
    Map getDetectDetail(Detect detect);
    List<Map> getDetectMainList();

}
