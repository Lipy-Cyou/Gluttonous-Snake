package com.example.student.module.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.student.module.user.entity.UserEntity;
import com.example.student.module.user.mapper.UserMapper;
import com.example.student.module.user.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserEntity> implements UserService {

    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserEntity getByUsername(String username) {
        return baseMapper.selectByUsername(username);
    }

    @Override
    public UserEntity getByEmail(String email) {
        return baseMapper.selectByEmail(email);
    }

    @Override
    public UserEntity getByPhone(String phone) {
        return baseMapper.selectByPhone(phone);
    }

    @Override
    public boolean createUser(UserEntity userEntity) {
        // 加密密码
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        return save(userEntity);
    }

    @Override
    public boolean updateUser(UserEntity userEntity) {
        return updateById(userEntity);
    }

    @Override
    public boolean deleteUser(Long id) {
        return removeById(id);
    }

    @Override
    public boolean resetPassword(Long id, String newPassword) {
        UserEntity userEntity = getById(id);
        if (userEntity == null) {
            return false;
        }
        // 加密新密码
        userEntity.setPassword(passwordEncoder.encode(newPassword));
        return updateById(userEntity);
    }
}
