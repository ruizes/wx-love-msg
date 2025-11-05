package com.xiake.service.user;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xiake.entity.User;

import java.util.List;

/**
 * 用户服务接口
 * @author vic_miao
 * @date 2025年11月5日
 */
public interface UserService extends IService<User> {
    /**
     * 获取所有启用推送的用户
     * @return 用户列表
     */
    List<User> getEnabledUsers();
    
    /**
     * 根据分组ID获取启用推送的用户
     * @param groupId 分组ID
     * @return 用户列表
     */
    List<User> getEnabledUsersByGroupId(Long groupId);
    
    /**
     * 根据城市获取启用推送的用户
     * @param city 城市名称
     * @return 用户列表
     */
    List<User> getEnabledUsersByCity(String city);
}