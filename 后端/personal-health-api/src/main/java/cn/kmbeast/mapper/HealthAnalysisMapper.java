package cn.kmbeast.mapper;

import cn.kmbeast.pojo.dto.query.extend.HealthAnalysisQueryDto;
import cn.kmbeast.pojo.entity.HealthAnalysisData;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HealthAnalysisMapper {
    List<HealthAnalysisData> getHealthDataByTimeRange (HealthAnalysisQueryDto healthAnalysisQueryDto);
}
