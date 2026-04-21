package com.xiake.chat.controller;

import com.xiake.chat.entity.ChatMessage;
import com.xiake.chat.entity.EmotionAnalysisResult;
import com.xiake.chat.service.ChatService;
import com.xiake.chat.service.EmotionAnalysisService;
import com.xiake.common.result.ResponseApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat")
@Slf4j
public class ChatController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private EmotionAnalysisService emotionAnalysisService;

    @PostMapping("/send")
    public ResponseApi<ChatMessage> sendMessage(@RequestParam String message) {
        try {
            log.info("收到用户消息: {}", message);
            ChatMessage response = chatService.processUserMessage(message);
            return ResponseApi.success(response);
        } catch (Exception e) {
            log.error("发送消息失败", e);
            return ResponseApi.fail("发送消息失败: " + e.getMessage());
        }
    }

    @GetMapping("/history")
    public ResponseApi<List<ChatMessage>> getChatHistory() {
        try {
            List<ChatMessage> history = chatService.getChatHistory();
            return ResponseApi.success(history);
        } catch (Exception e) {
            log.error("获取聊天历史失败", e);
            return ResponseApi.fail("获取聊天历史失败: " + e.getMessage());
        }
    }

    @PostMapping("/clear")
    public ResponseApi<Void> clearChatHistory() {
        try {
            chatService.clearChatHistory();
            return ResponseApi.success(null);
        } catch (Exception e) {
            log.error("清空聊天历史失败", e);
            return ResponseApi.fail("清空聊天历史失败: " + e.getMessage());
        }
    }

    @PostMapping("/analyze")
    public ResponseApi<EmotionAnalysisResult> analyzeEmotion(@RequestParam String text) {
        try {
            log.info("分析情感: {}", text);
            EmotionAnalysisResult result = emotionAnalysisService.analyzeEmotion(text);
            return ResponseApi.success(result);
        } catch (Exception e) {
            log.error("情感分析失败", e);
            return ResponseApi.fail("情感分析失败: " + e.getMessage());
        }
    }
}
