package com.example.student.module.auth.controller;

import com.example.student.common.model.ResponseResult;
import com.example.student.module.auth.service.AuthService;
import com.example.student.module.user.entity.UserEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * 用户登录
     * @param loginParams 登录参数，包含 username 和 password
     * @return 登录结果
     */
    @PostMapping("/login")
    public ResponseResult<Map<String, Object>> login(@RequestBody Map<String, String> loginParams) {
        String username = loginParams.get("username");
        String password = loginParams.get("password");

        if (username == null || password == null) {
            return ResponseResult.fail(400, "用户名和密码不能为空");
        }

        return authService.login(username, password);
    }

    /**
     * 用户登出
     * @param authentication 认证信息
     * @param token JWT 令牌
     * @return 登出结果
     */
    @PostMapping("/logout")
    public ResponseResult<?> logout(Authentication authentication, @RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        return authService.logout(token);
    }

    /**
     * 获取用户信息
     * @param authentication 认证信息
     * @return 用户信息
     */
    @GetMapping("/info")
    public ResponseResult<UserEntity> getUserInfo(Authentication authentication) {
        // 从认证信息中获取用户ID
        // 这里简化处理，实际应该从 JWT 令牌中解析
        // 或者使用自定义的 UserDetails 实现
        Long userId = 1L; // 临时硬编码，实际应该从认证信息中获取
        return authService.getUserInfo(userId);
    }

    /**
     * 更新用户信息
     * @param authentication 认证信息
     * @param userEntity 用户实体
     * @return 更新结果
     */
    @PutMapping("/update")
    public ResponseResult<UserEntity> updateUserInfo(Authentication authentication, @RequestBody UserEntity userEntity) {
        // 从认证信息中获取用户ID
        Long userId = 1L; // 临时硬编码，实际应该从认证信息中获取
        return authService.updateUserInfo(userId, userEntity);
    }

    /**
     * 重置密码
     * @param authentication 认证信息
     * @param resetParams 重置密码参数，包含 oldPassword 和 newPassword
     * @return 重置结果
     */
    @PostMapping("/reset-password")
    public ResponseResult<?> resetPassword(Authentication authentication, @RequestBody Map<String, String> resetParams) {
        String oldPassword = resetParams.get("oldPassword");
        String newPassword = resetParams.get("newPassword");

        if (oldPassword == null || newPassword == null) {
            return ResponseResult.fail(400, "旧密码和新密码不能为空");
        }

        // 从认证信息中获取用户ID
        Long userId = 1L; // 临时硬编码，实际应该从认证信息中获取
        return authService.resetPassword(userId, oldPassword, newPassword);
    }
}
