package com.example.student.module.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.student.module.user.entity.UserEntity;

/**
 * 用户数据访问接口
 */
public interface UserMapper extends BaseMapper<UserEntity> {

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户实体
     */
    UserEntity selectByUsername(String username);

    /**
     * 根据邮箱查询用户
     * @param email 邮箱
     * @return 用户实体
     */
    UserEntity selectByEmail(String email);

    /**
     * 根据手机号查询用户
     * @param phone 手机号
     * @return 用户实体
     */
    UserEntity selectByPhone(String phone);
}
