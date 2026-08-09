package backend.mapper;

import backend.entity.Detect;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * back-end - DetectMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component
public interface DetectMapper {
    int saveDetect(Detect detect);
    List<Map>  queryDetectList(Map detectMap);
    Map getDetectDetail(Detect detect);
    List<Map>  getDetectMainList();

}
