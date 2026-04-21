package com.xiake.chat.service.impl;

import com.xiake.chat.entity.EmotionAnalysisResult;
import com.xiake.chat.entity.EmotionType;
import com.xiake.chat.service.EmotionAnalysisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("emotionAnalysisService")
@Slf4j
public class EmotionAnalysisServiceImpl implements EmotionAnalysisService {

    private static final Map<EmotionType, List<String>> EMOTION_KEYWORDS = new HashMap<>();

    static {
        EMOTION_KEYWORDS.put(EmotionType.ANGRY, Arrays.asList(
                "生气", "愤怒", "火大", "气死", "气死人", "生气了", "很生气",
                "烦死", "烦透了", "讨厌", "真讨厌", "可恶", "过分",
                "滚", "走开", "别理我", "不想理你", "闭嘴", "少说两句",
                "凭什么", "为什么", "怎么这样", "受不了", "忍不了",
                "冷战", "冷战中", "不理你了", "不想说话", "别烦我"
        ));

        EMOTION_KEYWORDS.put(EmotionType.SAD, Arrays.asList(
                "难过", "伤心", "难受", "心痛", "心疼", "委屈", "好委屈",
                "哭", "流泪", "想哭", "哭了", "落泪", "眼泪",
                "不开心", "不高兴", "心情不好", "情绪低落", "低落",
                "孤单", "孤独", "寂寞", "一个人",
                "失望透顶", "心凉", "寒心", "受伤", "受伤害"
        ));

        EMOTION_KEYWORDS.put(EmotionType.DISAPPOINTED, Arrays.asList(
                "失望", "算了", "算了吧", "就这样吧", "随便", "无所谓",
                "你看着办", "都行", "随便你", "无所谓了",
                "没什么", "没事", "不用了", "不必了",
                "我没事", "真没事", "不用管我", "别管我",
                "算了就这样", "没什么好说的", "不想说"
        ));

        EMOTION_KEYWORDS.put(EmotionType.ANXIOUS, Arrays.asList(
                "担心", "害怕", "紧张", "睡不着", "怎么办", "好烦",
                "焦虑", "不安", "心慌", "心乱", "忐忑",
                "会不会", "能不能", "要不要", "是不是",
                "好担心", "好害怕", "很担心", "很害怕",
                "压力大", "好累", "好累啊", "好累哦"
        ));

        EMOTION_KEYWORDS.put(EmotionType.HAPPY, Arrays.asList(
                "开心", "高兴", "快乐", "幸福", "甜蜜", "喜欢",
                "想你", "想念", "爱你", "爱", "宝贝", "亲爱的",
                "好开心", "好高兴", "很开心", "很高兴",
                "太好了", "真棒", "真好", "太好了",
                "期待", "盼着", "等着", "想见你"
        ));
    }

    @Override
    public EmotionAnalysisResult analyzeEmotion(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new EmotionAnalysisResult(EmotionType.NEUTRAL, 1.0, "没有文本内容", "neutral");
        }

        String lowerText = text.toLowerCase();
        Map<EmotionType, Integer> emotionCounts = new HashMap<>();
        String matchedReason = "";
        double maxConfidence = 0.0;
        EmotionType dominantEmotion = EmotionType.NEUTRAL;

        for (Map.Entry<EmotionType, List<String>> entry : EMOTION_KEYWORDS.entrySet()) {
            EmotionType emotionType = entry.getKey();
            List<String> keywords = entry.getValue();
            int count = 0;
            String matchedKeyword = "";

            for (String keyword : keywords) {
                if (lowerText.contains(keyword)) {
                    count++;
                    matchedKeyword = keyword;
                }
            }

            if (count > 0) {
                emotionCounts.put(emotionType, count);
                double confidence = Math.min(1.0, count * 0.3);
                if (confidence > maxConfidence) {
                    maxConfidence = confidence;
                    dominantEmotion = emotionType;
                    matchedReason = "检测到关键词: " + matchedKeyword;
                }
            }
        }

        String suggestedResponseType = getSuggestedResponseType(dominantEmotion);
        return new EmotionAnalysisResult(dominantEmotion, maxConfidence, matchedReason, suggestedResponseType);
    }

    @Override
    public EmotionAnalysisResult analyzeEmotionFromMessages(List<String> messages) {
        if (messages == null || messages.isEmpty()) {
            return new EmotionAnalysisResult(EmotionType.NEUTRAL, 1.0, "没有消息历史", "neutral");
        }

        Map<EmotionType, Integer> totalEmotionCounts = new HashMap<>();
        StringBuilder allReasons = new StringBuilder();

        for (String message : messages) {
            EmotionAnalysisResult result = analyzeEmotion(message);
            if (result.getEmotionType() != EmotionType.NEUTRAL) {
                totalEmotionCounts.merge(result.getEmotionType(), 1, Integer::sum);
                if (allReasons.length() > 0) {
                    allReasons.append("; ");
                }
                allReasons.append(result.getReason());
            }
        }

        if (totalEmotionCounts.isEmpty()) {
            return new EmotionAnalysisResult(EmotionType.NEUTRAL, 0.8, "未检测到强烈情绪", "neutral");
        }

        EmotionType dominantEmotion = totalEmotionCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();

        int totalMatches = totalEmotionCounts.values().stream().mapToInt(Integer::intValue).sum();
        double confidence = Math.min(1.0, totalMatches * 0.25);
        String suggestedResponseType = getSuggestedResponseType(dominantEmotion);

        return new EmotionAnalysisResult(dominantEmotion, confidence, allReasons.toString(), suggestedResponseType);
    }

    @Override
    public boolean isNegativeEmotion(EmotionAnalysisResult result) {
        if (result == null) {
            return false;
        }
        EmotionType type = result.getEmotionType();
        return type == EmotionType.ANGRY || type == EmotionType.SAD || 
               type == EmotionType.DISAPPOINTED || type == EmotionType.ANXIOUS;
    }

    private String getSuggestedResponseType(EmotionType emotionType) {
        switch (emotionType) {
            case ANGRY:
                return "comfort_angry";
            case SAD:
                return "comfort_sad";
            case DISAPPOINTED:
                return "comfort_disappointed";
            case ANXIOUS:
                return "comfort_anxious";
            case HAPPY:
                return "happy_response";
            default:
                return "neutral_response";
        }
    }
}
