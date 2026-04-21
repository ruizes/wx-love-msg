package com.xiake.chat.service;

import com.xiake.chat.entity.EmotionAnalysisResult;

import java.util.List;

public interface EmotionAnalysisService {
    EmotionAnalysisResult analyzeEmotion(String text);
    EmotionAnalysisResult analyzeEmotionFromMessages(List<String> messages);
    boolean isNegativeEmotion(EmotionAnalysisResult result);
}
