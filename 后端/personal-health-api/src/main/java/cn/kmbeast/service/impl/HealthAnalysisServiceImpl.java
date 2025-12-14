package cn.kmbeast.service.impl;

import cn.kmbeast.mapper.HealthAnalysisMapper;
import cn.kmbeast.pojo.api.Result;
import cn.kmbeast.pojo.dto.query.extend.HealthAnalysisQueryDto;
import cn.kmbeast.pojo.entity.HealthAnalysisData;
import cn.kmbeast.service.HealthAnalysisService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class HealthAnalysisServiceImpl implements HealthAnalysisService {
    @Resource
    private ChatClient chatClient;
    @Resource
    private HealthAnalysisMapper healthAnalysisMapper;

    @Override
    public Result<String> batchAnalysis(HealthAnalysisQueryDto dto) {
        try {
            if (dto.getUserId() == null) {
                return new Result<>(400, "用户ID不能为空");
            }

            List<HealthAnalysisData> rawData = Optional.ofNullable(healthAnalysisMapper.getHealthDataByTimeRange(dto))
                    .orElse(Collections.emptyList());

            if (rawData.isEmpty()) {
                return new Result<>(404, "该时间段内无健康数据");
            }

            // 改为整体分析逻辑
            String analysisResults = safeGenerateAnalysis(rawData);

            return new Result<>(200, analysisResults);
        } catch (Exception e) {
            log.error("服务处理异常", e);
            return new Result<>(500, "服务处理异常");
        }
    }

    private String safeGenerateAnalysis(List<HealthAnalysisData> dataList) {
        try {
            return generateBatchAnalysis(dataList);
        } catch (Exception e) {
            return createBatchFallbackResponse();
        }
    }

    private String generateBatchAnalysis(List<HealthAnalysisData> dataList) {
        String dataSummary = dataList.stream()
                .map(d -> String.format("指标：%s 数值：%s 记录时间：%s",
                        d.getName(), d.getValue(), d.getCreateTime()))
                .collect(Collectors.joining("\n"));

        String prompt = String.format(
                "请根据以下时间段内的所有健康数据，生成包含以下字段的JSON：\n" +
                        "- status（整体健康状况：优秀/良好/注意/警告）\n" +
                        "- analysis（综合医学分析，不超过150字）\n" +
                        "- advice（具体改善建议）\n\n" +
                        "原始数据汇总：\n%s",
                dataSummary);

        String response = chatClient.prompt()
                .user(u -> u.text(prompt).param("response_format", "json"))
                .call()
                .content();

        // 去除 Markdown 语法
        return response.replace("```json", "").replace("```", "").trim();
    }

    private String createBatchFallbackResponse() {
        return "{\"status\":\"SYSTEM_BUSY\",\"analysis\":\"系统繁忙，综合解析失败\",\"advice\":\"请稍后重试或联系客服\"}";
    }
}