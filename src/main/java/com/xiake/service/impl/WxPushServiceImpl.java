package com.xiake.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.xiake.entity.User;
import com.xiake.entity.MessageTemplate;
import com.xiake.entity.Festival;
import com.xiake.service.JiTangMsgService;
import com.xiake.service.WxPushService;
import com.xiake.service.user.UserService;
import com.xiake.service.template.MessageTemplateService;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.api.impl.WxMpServiceImpl;
import me.chanjar.weixin.mp.bean.template.WxMpTemplateData;
import me.chanjar.weixin.mp.bean.template.WxMpTemplateMessage;
import me.chanjar.weixin.mp.config.impl.WxMpDefaultConfigImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 微信推送服务实现类
 * @author vic_miao
 * @date 2025年11月5日
 */
@Service
@Slf4j
public class WxPushServiceImpl implements WxPushService {
    @Value("${wx.mp.appId:#{null}}")
    private String appId;
    @Value("${wx.mp.secret:#{null}}")
    private String secret;
    @Value("${wx.mp.templateId}")
    private String templateId;

    @Autowired
    private UserService userService;
    @Autowired
    private MessageTemplateService messageTemplateService;
    @Autowired
    private JiTangMsgService jiTangMsgService;

    private WxMpService wxMpService;

    /**
     * 初始化微信服务
     */
    private void initWxService() {
        if (wxMpService == null) {
            WxMpDefaultConfigImpl wxMpConfigStorage = new WxMpDefaultConfigImpl();
            wxMpConfigStorage.setAppId(appId);
            wxMpConfigStorage.setSecret(secret);
            wxMpService = new WxMpServiceImpl();
            wxMpService.setWxMpConfigStorage(wxMpConfigStorage);
        }
    }

    @Override
    public boolean pushToUser(User user, MessageTemplate template, Map<String, Object> params) {
        if (user == null || StringUtils.isEmpty(user.getOpenid()) || template == null) {
            return false;
        }

        initWxService();

        // 替换模板变量
        String content = messageTemplateService.replaceTemplateVariables(template.getContent(), params);

        // 构建模板消息
        WxMpTemplateMessage templateMessage = WxMpTemplateMessage.builder()
                .toUser(user.getOpenid())
                .templateId(templateId)
                .build();

        // 设置模板数据
        templateMessage.addData(new WxMpTemplateData("first", "亲爱的" + user.getUsername() + ",", "#0030EE"));
        templateMessage.addData(new WxMpTemplateData("city", user.getCity(), "#0099FF"));
        // 这里可以根据实际模板需求添加更多数据
        templateMessage.addData(new WxMpTemplateData("content", content, "#A417C7"));

        try {
            wxMpService.getTemplateMsgService().sendTemplateMsg(templateMessage);
            log.info("向用户推送消息成功，openid: {}, 内容: {}", user.getOpenid(), content);
            return true;
        } catch (WxErrorException e) {
            log.error("向用户推送消息失败，openid: {}, 错误信息: {}", user.getOpenid(), e.getMessage());
            return false;
        }
    }

    @Override
    public boolean pushToUsers(List<User> users, MessageTemplate template, Map<String, Object> params) {
        if (users == null || users.isEmpty() || template == null) {
            return false;
        }

        boolean allSuccess = true;
        for (User user : users) {
            boolean success = pushToUser(user, template, params);
            if (!success) {
                allSuccess = false;
            }
        }
        return allSuccess;
    }

    @Override
    public boolean pushToGroup(Long groupId, MessageTemplate template, Map<String, Object> params) {
        if (groupId == null || template == null) {
            return false;
        }

        List<User> users = userService.getEnabledUsersByGroupId(groupId);
        return pushToUsers(users, template, params);
    }

    @Override
    public boolean pushFestivalBlessing(Festival festival) {
        if (festival == null || StringUtils.isEmpty(festival.getContent())) {
            return false;
        }

        // 获取所有启用推送的用户
        List<User> users = userService.getEnabledUsers();
        if (users.isEmpty()) {
            log.info("没有启用推送的用户");
            return true;
        }

        // 创建节日祝福模板
        MessageTemplate template = new MessageTemplate();
        template.setContent(festival.getContent());

        // 推送节日祝福
        boolean allSuccess = true;
        for (User user : users) {
            Map<String, Object> params = Map.of(
                    "username", user.getUsername(),
                    "festival", festival.getName()
            );
            boolean success = pushToUser(user, template, params);
            if (!success) {
                allSuccess = false;
            }
        }
        return allSuccess;
    }

    @Override
    public boolean pushDailyMessage() {
        // 获取所有启用推送的用户
        List<User> users = userService.getEnabledUsers();
        if (users.isEmpty()) {
            log.info("没有启用推送的用户");
            return true;
        }

        // 按城市分组，减少天气API调用次数
        Map<String, List<User>> usersByCity = users.stream()
                .collect(Collectors.groupingBy(User::getCity));

        boolean allSuccess = true;

        for (Map.Entry<String, List<User>> entry : usersByCity.entrySet()) {
            String city = entry.getKey();
            List<User> cityUsers = entry.getValue();

            try {
                // 获取天气信息
                JSONObject weather = jiTangMsgService.getWeatherFromThird(city);
                if (weather == null) {
                    log.error("获取城市天气失败，城市: {}", city);
                    allSuccess = false;
                    continue;
                }

                // 获取心灵鸡汤
                String jiTangMsg = jiTangMsgService.getMsgFromThird();

                // 构建模板参数
                Map<String, Object> params = Map.of(
                        "weather", weather.getJSONObject("realtime").getString("info"),
                        "temperature", weather.getJSONObject("realtime").getString("temperature") + "℃",
                        "humidity", weather.getJSONObject("realtime").getString("humidity") + "%",
                        "jiTangMsg", jiTangMsg != null ? jiTangMsg : ""
                );

                // 获取日常推送模板
                List<MessageTemplate> templates = messageTemplateService.getEnabledTemplatesByType(1);
                if (templates.isEmpty()) {
                    log.error("没有启用的日常推送模板");
                    allSuccess = false;
                    continue;
                }

                // 使用第一个模板
                MessageTemplate template = templates.get(0);

                // 向该城市的所有用户推送消息
                boolean success = pushToUsers(cityUsers, template, params);
                if (!success) {
                    allSuccess = false;
                }

            } catch (UnsupportedEncodingException e) {
                log.error("获取天气信息失败，城市: {}", city, e);
                allSuccess = false;
            }
        }

        return allSuccess;
    }
}