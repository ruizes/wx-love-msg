package com.xiake.service.group;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xiake.entity.Group;

/**
 * 用户分组服务接口
 * @author vic_miao
 * @date 2025年11月5日
 */
public interface GroupService extends IService<Group> {
    /**
     * 根据分组名称获取分组信息
     * @param name 分组名称
     * @return 分组信息
     */
    Group getGroupByName(String name);
}