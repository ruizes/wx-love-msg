package com.xiake.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiake.entity.Group;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户分组Mapper接口
 * @author vic_miao
 * @date 2025年11月5日
 */
@Mapper
public interface GroupMapper extends BaseMapper<Group> {
}