package com.xiake.service.template.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiake.entity.MessageTemplate;
import com.xiake.mapper.MessageTemplateMapper;
import com.xiake.service.template.MessageTemplateService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 消息模板服务实现类
 * @author vic_miao
 * @date 2025年11月5日
 */
@Service
public class MessageTemplateServiceImpl extends ServiceImpl<MessageTemplateMapper, MessageTemplate> implements MessageTemplateService {
    // 模板变量正则表达式，匹配${variable}格式
    private static final Pattern TEMPLATE_VARIABLE_PATTERN = Pattern.compile("\\$\\{([^}]+)\\}");

    @Override
    public List<MessageTemplate> getEnabledTemplates() {
        LambdaQueryWrapper<MessageTemplate> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MessageTemplate::getEnabled, true);
        return list(queryWrapper);
    }

    @Override
    public List<MessageTemplate> getEnabledTemplatesByType(Integer type) {
        LambdaQueryWrapper<MessageTemplate> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MessageTemplate::getEnabled, true)
                    .eq(MessageTemplate::getType, type);
        return list(queryWrapper);
    }

    @Override
    public List<MessageTemplate> getEnabledTemplatesByGroupId(Long groupId) {
        LambdaQueryWrapper<MessageTemplate> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MessageTemplate::getEnabled, true)
                    .eq(MessageTemplate::getGroupId, groupId);
        return list(queryWrapper);
    }

    @Override
    public String replaceTemplateVariables(String templateContent, Map<String, Object> params) {
        if (templateContent == null || templateContent.isEmpty() || params == null || params.isEmpty()) {
            return templateContent;
        }

        Matcher matcher = TEMPLATE_VARIABLE_PATTERN.matcher(templateContent);
        StringBuffer sb = new StringBuffer();

        while (matcher.find()) {
            String variableName = matcher.group(1);
            Object value = params.get(variableName);
            String replacement = value != null ? value.toString() : "";
            matcher.appendReplacement(sb, replacement);
        }

        matcher.appendTail(sb);
        return sb.toString();
    }
}