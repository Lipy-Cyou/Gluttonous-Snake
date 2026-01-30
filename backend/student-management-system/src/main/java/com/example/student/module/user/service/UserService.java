package com.example.student.module.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.student.module.user.entity.UserEntity;

/**
 * 用户服务接口
 */
public interface UserService extends IService<UserEntity> {

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户实体
     */
    UserEntity getByUsername(String username);

    /**
     * 根据邮箱查询用户
     * @param email 邮箱
     * @return 用户实体
     */
    UserEntity getByEmail(String email);

    /**
     * 根据手机号查询用户
     * @param phone 手机号
     * @return 用户实体
     */
    UserEntity getByPhone(String phone);

    /**
     * 创建用户
     * @param userEntity 用户实体
     * @return 是否创建成功
     */
    boolean createUser(UserEntity userEntity);

    /**
     * 更新用户信息
     * @param userEntity 用户实体
     * @return 是否更新成功
     */
    boolean updateUser(UserEntity userEntity);

    /**
     * 删除用户
     * @param id 用户ID
     * @return 是否删除成功
     */
    boolean deleteUser(Long id);

    /**
     * 重置密码
     * @param id 用户ID
     * @param newPassword 新密码
     * @return 是否重置成功
     */
    boolean resetPassword(Long id, String newPassword);
}
