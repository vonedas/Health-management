package cn.kmbeast.controller;

import cn.kmbeast.pojo.api.Result;
import cn.kmbeast.pojo.dto.query.extend.HealthAnalysisQueryDto;
import cn.kmbeast.service.HealthAnalysisService;
import jakarta.annotation.Resource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.ZonedDateTime;


@RestController
@RequestMapping("/health-analysis")
public class HealthAnalysisController {
    @Resource
    private HealthAnalysisService healthAnalysisService;

    @GetMapping("/batch-analysis")
    public Result<String> getHealthAnalysisBatch(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) ZonedDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) ZonedDateTime endTime,
            @RequestParam(required = false) Long healthModelConfigId,
            @RequestParam Long userId) {

        HealthAnalysisQueryDto dto = new HealthAnalysisQueryDto();
        dto.setStartTime(startTime.toLocalDateTime());
        dto.setEndTime(endTime.toLocalDateTime());
        dto.setHealthModelConfigId(healthModelConfigId);
        dto.setUserId(userId);

        return healthAnalysisService.batchAnalysis(dto);
    }
}