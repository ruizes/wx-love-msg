package com.xiake.chat.service.impl;

import com.xiake.chat.entity.ChatMessage;
import com.xiake.chat.entity.EmotionAnalysisResult;
import com.xiake.chat.service.ChatService;
import com.xiake.chat.service.ComfortMessageService;
import com.xiake.chat.service.EmotionAnalysisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service("chatService")
@Slf4j
public class ChatServiceImpl implements ChatService {

    private final List<ChatMessage> chatHistory = new ArrayList<>();
    private final AtomicLong messageIdGenerator = new AtomicLong(1);

    @Autowired
    private EmotionAnalysisService emotionAnalysisService;

    @Autowired
    private ComfortMessageService comfortMessageService;

    @Override
    public ChatMessage sendMessage(String sender, String content, String type) {
        ChatMessage message = new ChatMessage();
        message.setId(messageIdGenerator.getAndIncrement());
        message.setSender(sender);
        message.setContent(content);
        message.setType(type);
        
        chatHistory.add(message);
        log.info("消息已添加到聊天历史: 发送者={}, 内容={}", sender, content);
        
        return message;
    }

    @Override
    public List<ChatMessage> getChatHistory() {
        return new ArrayList<>(chatHistory);
    }

    @Override
    public void clearChatHistory() {
        chatHistory.clear();
        log.info("聊天历史已清空");
    }

    @Override
    public ChatMessage generateComfortResponse(String userMessage) {
        EmotionAnalysisResult analysis = emotionAnalysisService.analyzeEmotion(userMessage);
        
        log.info("情感分析结果: 情绪类型={}, 置信度={}, 建议响应类型={}", 
                analysis.getEmotionType(), analysis.getConfidence(), analysis.getSuggestedResponseType());

        String responseContent;
        
        if (emotionAnalysisService.isNegativeEmotion(analysis)) {
            responseContent = comfortMessageService.generateComfortMessage(analysis);
            log.info("检测到负面情绪，生成安慰消息: {}", responseContent);
        } else if (analysis.getEmotionType().getCode().equals("happy")) {
            responseContent = comfortMessageService.generateComfortMessageByType("happy_response");
            log.info("检测到正面情绪，生成回应消息: {}", responseContent);
        } else {
            responseContent = comfortMessageService.generateComfortMessageByType("neutral_response");
            log.info("检测到中性情绪，生成普通回应: {}", responseContent);
        }

        return sendMessage("系统", responseContent, "comfort");
    }

    @Override
    public ChatMessage processUserMessage(String content) {
        ChatMessage userMessage = sendMessage("用户", content, "user");
        log.info("处理用户消息: {}", content);
        
        ChatMessage response = generateComfortResponse(content);
        
        return response;
    }
}
