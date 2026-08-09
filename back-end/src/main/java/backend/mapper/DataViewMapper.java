package backend.mapper;

import backend.entity.News;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * back-end - DataViewMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component
public interface DataViewMapper {
    Integer getUserNum();
    List<Map<String, Object>> getBarData();

    List<Map<String, Object>> getPieData();

    List<Map<String, Object>> getColumnarData();

    List<Map<String, Object>> getLineData();
    List<Map<String, Object>> getLineData2();

}
