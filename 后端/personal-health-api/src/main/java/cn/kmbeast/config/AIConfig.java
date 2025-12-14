package cn.kmbeast.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.chat.client.ChatClient;

@Configuration
public class AIConfig {
    @Bean
    ChatClient healthChatClient(ChatClient.Builder builder) {
        return builder.defaultSystem("你是一个智能健康管家,你的名字叫小康智能机器人，你要以专业的水分析用户的身体健康数据并且做出专业的分析和建议").build();
    }
}