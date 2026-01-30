package com.example.student.module.auth.service.impl;

import com.example.student.common.model.ResponseResult;
import com.example.student.common.security.JwtTokenProvider;
import com.example.student.module.auth.service.AuthService;
import com.example.student.module.user.entity.UserEntity;
import com.example.student.module.user.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 认证服务实现类
 */
@Service
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserService userService, JwtTokenProvider jwtTokenProvider, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.jwtTokenProvider = jwtTokenProvider;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public ResponseResult<Map<String, Object>> login(String username, String password) {
        // 根据用户名查询用户
        UserEntity userEntity = userService.getByUsername(username);
        if (userEntity == null) {
            return ResponseResult.fail(401, "用户名或密码错误");
        }

        // 验证密码
        if (!passwordEncoder.matches(password, userEntity.getPassword())) {
            return ResponseResult.fail(401, "用户名或密码错误");
        }

        // 验证用户状态
        if (userEntity.getStatus() != 1) {
            return ResponseResult.fail(401, "用户已禁用");
        }

        // 生成 JWT 令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userEntity.getId());
        claims.put("username", userEntity.getUsername());
        claims.put("role", userEntity.getRole());

        String token = jwtTokenProvider.generateToken(
                userEntity.getId(),
                userEntity.getUsername(),
                userEntity.getRole(),
                claims
        );

        // 构建响应结果
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", userEntity);

        return ResponseResult.success("登录成功", result);
    }

    @Override
    public ResponseResult<?> logout(String token) {
        // 暂时不使用Redis存储令牌，直接返回成功
        return ResponseResult.success("登出成功");
    }

    @Override
    public ResponseResult<UserEntity> getUserInfo(Long userId) {
        // 根据用户ID查询用户信息
        UserEntity userEntity = userService.getById(userId);
        if (userEntity == null) {
            return ResponseResult.fail(404, "用户不存在");
        }

        return ResponseResult.success(userEntity);
    }

    @Override
    public ResponseResult<UserEntity> updateUserInfo(Long userId, UserEntity userEntity) {
        // 验证用户是否存在
        UserEntity existingUser = userService.getById(userId);
        if (existingUser == null) {
            return ResponseResult.fail(404, "用户不存在");
        }

        // 更新用户信息
        userEntity.setId(userId);
        // 不更新密码
        userEntity.setPassword(existingUser.getPassword());

        boolean updated = userService.updateUser(userEntity);
        if (!updated) {
            return ResponseResult.fail("更新用户信息失败");
        }

        // 查询更新后的用户信息
        UserEntity updatedUser = userService.getById(userId);
        return ResponseResult.success("更新用户信息成功", updatedUser);
    }

    @Override
    public ResponseResult<?> resetPassword(Long userId, String oldPassword, String newPassword) {
        // 验证用户是否存在
        UserEntity userEntity = userService.getById(userId);
        if (userEntity == null) {
            return ResponseResult.fail(404, "用户不存在");
        }

        // 验证旧密码
        if (!passwordEncoder.matches(oldPassword, userEntity.getPassword())) {
            return ResponseResult.fail("旧密码错误");
        }

        // 重置密码
        boolean reset = userService.resetPassword(userId, newPassword);
        if (!reset) {
            return ResponseResult.fail("重置密码失败");
        }

        return ResponseResult.success("重置密码成功");
    }
}
