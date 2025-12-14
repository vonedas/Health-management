package cn.kmbeast.service;

import cn.kmbeast.pojo.api.Result;
import cn.kmbeast.pojo.dto.query.extend.HealthAnalysisQueryDto;

public interface HealthAnalysisService {
    Result<String> batchAnalysis(HealthAnalysisQueryDto dto);
}