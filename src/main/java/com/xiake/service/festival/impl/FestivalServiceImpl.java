package com.xiake.service.festival.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiake.entity.Festival;
import com.xiake.mapper.FestivalMapper;
import com.xiake.service.festival.FestivalService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 节日服务实现类
 * @author vic_miao
 * @date 2025年11月5日
 */
@Service
public class FestivalServiceImpl extends ServiceImpl<FestivalMapper, Festival> implements FestivalService {
    // 日期格式化器（MM-dd）
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM-dd");

    @Override
    public List<Festival> getEnabledFestivals() {
        LambdaQueryWrapper<Festival> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Festival::getEnabled, true);
        return list(queryWrapper);
    }

    @Override
    public List<Festival> getFestivalsByDate(String date) {
        LambdaQueryWrapper<Festival> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Festival::getEnabled, true)
                    .eq(Festival::getDate, date);
        return list(queryWrapper);
    }

    @Override
    public List<Festival> getFestivalsByDateAndType(String date, Integer type) {
        LambdaQueryWrapper<Festival> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Festival::getEnabled, true)
                    .eq(Festival::getDate, date)
                    .eq(Festival::getType, type);
        return list(queryWrapper);
    }

    @Override
    public List<Festival> checkTodayFestivals() {
        // 获取今天的日期（格式：MM-dd）
        String today = LocalDate.now().format(DATE_FORMATTER);
        return getFestivalsByDate(today);
    }
}