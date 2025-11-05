package com.xiake.service.template;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xiake.entity.MessageTemplate;

import java.util.List;

/**
 * 消息模板服务接口
 * @author vic_miao
 * @date 2025年11月5日
 */
public interface MessageTemplateService extends IService<MessageTemplate> {
    /**
     * 获取所有启用的消息模板
     * @return 消息模板列表
     */
    List<MessageTemplate> getEnabledTemplates();
    
    /**
     * 根据模板类型获取启用的消息模板
     * @param type 模板类型
     * @return 消息模板列表
     */
    List<MessageTemplate> getEnabledTemplatesByType(Integer type);
    
    /**
     * 根据分组ID获取启用的消息模板
     * @param groupId 分组ID
     * @return 消息模板列表
     */
    List<MessageTemplate> getEnabledTemplatesByGroupId(Long groupId);
    
    /**
     * 替换模板变量
     * @param templateContent 模板内容
     * @param params 变量参数
     * @return 替换后的内容
     */
    String replaceTemplateVariables(String templateContent, java.util.Map<String, Object> params);
}