package com.xiake.service.festival;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xiake.entity.Festival;

import java.util.List;

/**
 * 节日服务接口
 * @author vic_miao
 * @date 2025年11月5日
 */
public interface FestivalService extends IService<Festival> {
    /**
     * 获取所有启用的节日
     * @return 节日列表
     */
    List<Festival> getEnabledFestivals();
    
    /**
     * 根据日期获取节日信息
     * @param date 日期（格式：MM-dd）
     * @return 节日列表
     */
    List<Festival> getFestivalsByDate(String date);
    
    /**
     * 根据日期和类型获取节日信息
     * @param date 日期（格式：MM-dd）
     * @param type 节日类型
     * @return 节日列表
     */
    List<Festival> getFestivalsByDateAndType(String date, Integer type);
    
    /**
     * 检查今天是否有节日
     * @return 节日列表
     */
    List<Festival> checkTodayFestivals();
}