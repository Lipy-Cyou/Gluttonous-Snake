package com.example.student.module.auth.service;

import com.example.student.common.model.ResponseResult;
import com.example.student.module.user.entity.UserEntity;

import java.util.Map;

/**
 * 认证服务接口
 */
public interface AuthService {

    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @return 登录结果，包含 token 和用户信息
     */
    ResponseResult<Map<String, Object>> login(String username, String password);

    /**
     * 用户登出
     * @param token JWT 令牌
     * @return 登出结果
     */
    ResponseResult<?> logout(String token);

    /**
     * 获取用户信息
     * @param userId 用户ID
     * @return 用户信息
     */
    ResponseResult<UserEntity> getUserInfo(Long userId);

    /**
     * 更新用户信息
     * @param userId 用户ID
     * @param userEntity 用户实体
     * @return 更新结果
     */
    ResponseResult<UserEntity> updateUserInfo(Long userId, UserEntity userEntity);

    /**
     * 重置密码
     * @param userId 用户ID
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return 重置结果
     */
    ResponseResult<?> resetPassword(Long userId, String oldPassword, String newPassword);
}
