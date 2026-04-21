package com.xiake.chat.service.impl;

import com.xiake.chat.entity.EmotionAnalysisResult;
import com.xiake.chat.service.ComfortMessageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

@Service("comfortMessageService")
@Slf4j
public class ComfortMessageServiceImpl implements ComfortMessageService {

    private static final Map<String, List<String>> COMFORT_MESSAGES = new HashMap<>();
    private static final Random RANDOM = new Random();

    static {
        COMFORT_MESSAGES.put("comfort_angry", Arrays.asList(
                "亲爱的，我知道你现在很生气，我真的很抱歉让你心情不好。能不能告诉我发生了什么？我想和你好好谈谈。",
                "宝贝，我感觉到你生气了，我心里也不好受。是我哪里做得不好吗？请告诉我，我会改的。",
                "我知道现在说什么可能都让你烦，但我真的很在乎你。等你气消一点了，我们好好聊聊好吗？",
                "对不起，是我让你生气了。我愿意听你倾诉，无论是什么，我都想和你一起面对。",
                "宝贝，别气坏了自己。我在这里，想和你好好沟通。有什么不开心的，都告诉我好不好？"
        ));

        COMFORT_MESSAGES.put("comfort_sad", Arrays.asList(
                "亲爱的，看到你难过，我心都碎了。能不能告诉我发生了什么？我想抱抱你，给你温暖。",
                "宝贝，我知道你现在心情不好，想哭就哭出来吧，我的肩膀永远给你靠。我一直都在。",
                "我能感觉到你的难过，虽然我不知道具体发生了什么，但我想让你知道，你不是一个人。有我在。",
                "亲爱的，别一个人扛着。告诉我，让我陪你一起面对。无论发生什么，我都会在你身边。",
                "宝贝，我心疼你。不管遇到什么困难，我们一起解决。想哭就哭，想说话就说，我永远都在。"
        ));

        COMFORT_MESSAGES.put("comfort_disappointed", Arrays.asList(
                "我知道我可能让你失望了，真的很抱歉。能不能告诉我你对什么失望？我想做得更好。",
                "亲爱的，我感觉到你好像有些失望。是我哪里没做好吗？请告诉我，我真的很想让你开心。",
                "我知道有时候我做得不够好，让你失望了。但我真的很在乎你，能不能给我机会改进？",
                "宝贝，看到你这样，我很难过。我想知道我能做些什么让你开心起来。我们好好谈谈好吗？",
                "我可能让你失望了，真的对不起。我想和你沟通，了解你的感受，然后一起找到解决的方法。"
        ));

        COMFORT_MESSAGES.put("comfort_anxious", Arrays.asList(
                "亲爱的，我知道你现在可能有点焦虑不安。别担心，有我在。我们一起面对，好吗？",
                "宝贝，我感觉到你好像有些紧张。深呼吸，放松一点。无论发生什么，我都会陪在你身边。",
                "别想太多了，有些事情不是你一个人的责任。让我和你一起分担，好吗？",
                "亲爱的，我知道你可能在担心什么。能不能告诉我？也许我们可以一起想办法解决。",
                "宝贝，别给自己太大压力。你已经做得很好了。累了就休息一下，我一直都在你身边。"
        ));

        COMFORT_MESSAGES.put("happy_response", Arrays.asList(
                "听到你开心，我也开心！有什么好事分享给我听听吗？",
                "真好，你开心就是我最大的快乐。今天有什么让你这么开心呢？",
                "哈哈，我也感受到你的快乐了！能不能告诉我发生了什么？",
                "看到你开心，我一整天的心情都变好了。是什么让你这么开心呀？",
                "亲爱的，你开心的样子真可爱。有什么开心的事，也让我沾沾喜气呗？"
        ));

        COMFORT_MESSAGES.put("neutral_response", Arrays.asList(
                "我收到你的消息了，有什么想和我分享的吗？",
                "在呢，有什么事吗？想和我聊聊吗？",
                "怎么了？想和我说说话吗？",
                "我在听着呢，有什么想聊的都可以告诉我。",
                "亲爱的，有什么事想和我分享吗？我一直都在。"
        ));

        COMFORT_MESSAGES.put("apology", Arrays.asList(
                "亲爱的，对不起，是我错了。我不应该那样做/那样说。请原谅我好不好？",
                "宝贝，我知道我错了。我真的很后悔让你不开心。能不能再给我一次机会？",
                "我知道我做得不对，让你伤心了。我真的很抱歉。我想弥补，告诉我该怎么做？",
                "亲爱的，对不起，都是我的错。我会改的，相信我。我们和好好不好？",
                "宝贝，我知道我不够好，但我真的很爱你。这次是我的错，请原谅我。我会更努力让你开心的。"
        ));

        COMFORT_MESSAGES.put("hug", Arrays.asList(
                "来，抱抱！无论发生什么，我都在你身边。",
                "一个大大的拥抱送给你，希望能让你感觉好一点。",
                "抱抱，亲爱的。我一直都在，想抱多久都可以。",
                "宝贝，让我抱抱你。有我在，别怕。",
                "一个温暖的拥抱，希望能给你力量和安慰。"
        ));
    }

    @Override
    public String generateComfortMessage(EmotionAnalysisResult emotionAnalysis) {
        if (emotionAnalysis == null) {
            return getRandomMessage("neutral_response");
        }

        String responseType = emotionAnalysis.getSuggestedResponseType();
        return generateComfortMessageByType(responseType);
    }

    @Override
    public String generateComfortMessageByType(String responseType) {
        if (responseType == null || responseType.isEmpty()) {
            responseType = "neutral_response";
        }

        List<String> messages = COMFORT_MESSAGES.get(responseType);
        if (messages == null || messages.isEmpty()) {
            messages = COMFORT_MESSAGES.get("neutral_response");
        }

        return getRandomMessage(messages);
    }

    @Override
    public String generateApologyMessage(String reason) {
        String baseMessage = getRandomMessage("apology");
        if (reason != null && !reason.isEmpty()) {
            return baseMessage + " 关于" + reason + "，我真的很抱歉。";
        }
        return baseMessage;
    }

    @Override
    public String generateHugMessage() {
        return getRandomMessage("hug");
    }

    private String getRandomMessage(String key) {
        List<String> messages = COMFORT_MESSAGES.get(key);
        return getRandomMessage(messages);
    }

    private String getRandomMessage(List<String> messages) {
        if (messages == null || messages.isEmpty()) {
            return "我一直都在你身边。";
        }
        int index = RANDOM.nextInt(messages.size());
        return messages.get(index);
    }
}
