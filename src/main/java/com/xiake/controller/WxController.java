package com.xiake.controller;

import com.xiake.service.WxPushService;
import com.xiake.service.festival.FestivalService;
import com.xiake.entity.Festival;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author vic_miao
 * @date 2022年8月23日 10点23分
 */
@RestController
@Slf4j
public class WxController {

    @Autowired
    private WxPushService wxPushService;
    
    @Autowired
    private FestivalService festivalService;


    @GetMapping("/wx/push")
    public String wxPush() {
        wxPushService.pushDailyMessage();
        return "推送成功";
    }

    @Scheduled(cron = "${wx.mp.cron:-}")
    public void autoPush() {
        wxPushService.pushDailyMessage();
        log.info("定时推送成功");
    }

    /**
     * 节日祝福定时任务
     * 每天早上8点检查当天是否有节日，并推送祝福消息
     */
    @Scheduled(cron = "0 0 8 * * ?")
    public void autoPushFestivalBlessing() {
        List<Festival> festivals = festivalService.checkTodayFestivals();
        if (festivals.isEmpty()) {
            log.info("今天没有节日，不推送祝福消息");
            return;
        }
        
        for (Festival festival : festivals) {
            boolean success = wxPushService.pushFestivalBlessing(festival);
            if (success) {
                log.info("节日祝福推送成功，节日: {}", festival.getName());
            } else {
                log.error("节日祝福推送失败，节日: {}", festival.getName());
            }
        }
    }

}
