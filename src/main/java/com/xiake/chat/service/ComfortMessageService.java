package com.xiake.chat.service;

import com.xiake.chat.entity.EmotionAnalysisResult;

public interface ComfortMessageService {
    String generateComfortMessage(EmotionAnalysisResult emotionAnalysis);
    String generateComfortMessageByType(String responseType);
    String generateApologyMessage(String reason);
    String generateHugMessage();
}
