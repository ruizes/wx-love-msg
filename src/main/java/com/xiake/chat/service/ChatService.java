package com.xiake.chat.service;

import com.xiake.chat.entity.ChatMessage;

import java.util.List;

public interface ChatService {
    ChatMessage sendMessage(String sender, String content, String type);
    List<ChatMessage> getChatHistory();
    void clearChatHistory();
    ChatMessage generateComfortResponse(String userMessage);
    ChatMessage processUserMessage(String content);
}
