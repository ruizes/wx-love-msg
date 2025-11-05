package com.xiake.service.user.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiake.entity.User;
import com.xiake.mapper.UserMapper;
import com.xiake.service.user.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务实现类
 * @author vic_miao
 * @date 2025年11月5日
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public List<User> getEnabledUsers() {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getEnabled, true);
        return list(queryWrapper);
    }

    @Override
    public List<User> getEnabledUsersByGroupId(Long groupId) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getEnabled, true)
                    .eq(User::getGroupId, groupId);
        return list(queryWrapper);
    }

    @Override
    public List<User> getEnabledUsersByCity(String city) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getEnabled, true)
                    .eq(User::getCity, city);
        return list(queryWrapper);
    }
}