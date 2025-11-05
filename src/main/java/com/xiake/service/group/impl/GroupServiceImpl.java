package com.xiake.service.group.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xiake.entity.Group;
import com.xiake.mapper.GroupMapper;
import com.xiake.service.group.GroupService;
import org.springframework.stereotype.Service;

/**
 * 用户分组服务实现类
 * @author vic_miao
 * @date 2025年11月5日
 */
@Service
public class GroupServiceImpl extends ServiceImpl<GroupMapper, Group> implements GroupService {
    @Override
    public Group getGroupByName(String name) {
        LambdaQueryWrapper<Group> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Group::getName, name);
        return getOne(queryWrapper);
    }
}