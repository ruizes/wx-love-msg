package com.xiake.service;

import com.xiake.entity.User;
import com.xiake.entity.MessageTemplate;
import com.xiake.entity.Festival;

import java.util.List;
import java.util.Map;

/**
 * 微信推送服务接口
 * @author vic_miao
 * @date 2025年11月5日
 */
public interface WxPushService {
    /**
     * 向单个用户推送消息
     * @param user 用户信息
     * @param template 消息模板
     * @param params 模板变量参数
     * @return 推送结果
     */
    boolean pushToUser(User user, MessageTemplate template, Map<String, Object> params);
    
    /**
     * 向多个用户推送消息
     * @param users 用户列表
     * @param template 消息模板
     * @param params 模板变量参数
     * @return 推送结果
     */
    boolean pushToUsers(List<User> users, MessageTemplate template, Map<String, Object> params);
    
    /**
     * 向分组用户推送消息
     * @param groupId 分组ID
     * @param template 消息模板
     * @param params 模板变量参数
     * @return 推送结果
     */
    boolean pushToGroup(Long groupId, MessageTemplate template, Map<String, Object> params);
    
    /**
     * 推送节日祝福消息
     * @param festival 节日信息
     * @return 推送结果
     */
    boolean pushFestivalBlessing(Festival festival);
    
    /**
     * 推送日常消息（天气、鸡汤等）
     * @return 推送结果
     */
    boolean pushDailyMessage();
}