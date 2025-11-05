package com.xiake.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xiake.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户Mapper接口
 * @author vic_miao
 * @date 2025年11月5日
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}