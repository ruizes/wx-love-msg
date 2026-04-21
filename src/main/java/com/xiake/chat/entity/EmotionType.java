package com.xiake.chat.entity;

public enum EmotionType {
    ANGRY("angry", "生气"),
    SAD("sad", "难过"),
    DISAPPOINTED("disappointed", "失望"),
    ANXIOUS("anxious", "焦虑"),
    HAPPY("happy", "开心"),
    NEUTRAL("neutral", "中性");

    private final String code;
    private final String description;

    EmotionType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
