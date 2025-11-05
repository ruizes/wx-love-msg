package com.xiake.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户实体类
 * @author vic_miao
 * @date 2025年11月5日
 */
@Data
@TableName("user")
public class User {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 微信openid
     */
    private String openid;
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 所在城市
     */
    private String city;
    
    /**
     * 所属分组ID
     */
    private Long groupId;
    
    /**
     * 生日（格式：MM-dd）
     */
    private String birthday;
    
    /**
     * 是否启用推送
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