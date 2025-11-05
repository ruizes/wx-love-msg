package com.xiake.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 消息模板实体类
 * @author vic_miao
 * @date 2025年11月5日
 */
@Data
@TableName("message_template")
public class MessageTemplate {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 模板名称
     */
    private String name;
    
    /**
     * 模板类型（1：日常推送，2：节日祝福）
     */
    private Integer type;
    
    /**
     * 模板内容
     */
    private String content;
    
    /**
     * 所属分组ID
     */
    private Long groupId;
    
    /**
     * 是否启用
     */
    private Boolean enabled;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}