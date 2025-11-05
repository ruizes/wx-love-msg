package com.xiake.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 节日实体类
 * @author vic_miao
 * @date 2025年11月5日
 */
@Data
@TableName("festival")
public class Festival {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 节日名称
     */
    private String name;
    
    /**
     * 节日日期（格式：MM-dd）
     */
    private String date;
    
    /**
     * 节日类型（1：公历节日，2：农历节日）
     */
    private Integer type;
    
    /**
     * 祝福内容
     */
    private String content;
    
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