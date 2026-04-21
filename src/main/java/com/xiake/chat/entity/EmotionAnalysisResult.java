package com.xiake.chat.entity;

public class EmotionAnalysisResult {
    private EmotionType emotionType;
    private double confidence;
    private String reason;
    private String suggestedResponseType;

    public EmotionAnalysisResult() {
    }

    public EmotionAnalysisResult(EmotionType emotionType, double confidence, String reason, String suggestedResponseType) {
        this.emotionType = emotionType;
        this.confidence = confidence;
        this.reason = reason;
        this.suggestedResponseType = suggestedResponseType;
    }

    public EmotionType getEmotionType() {
        return emotionType;
    }

    public void setEmotionType(EmotionType emotionType) {
        this.emotionType = emotionType;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getSuggestedResponseType() {
        return suggestedResponseType;
    }

    public void setSuggestedResponseType(String suggestedResponseType) {
        this.suggestedResponseType = suggestedResponseType;
    }
}
