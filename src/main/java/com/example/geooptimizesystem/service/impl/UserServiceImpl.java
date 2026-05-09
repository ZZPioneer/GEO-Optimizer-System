package com.example.geooptimizesystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.geooptimizesystem.entity.User;
import com.example.geooptimizesystem.mapper.UserMapper;
import com.example.geooptimizesystem.service.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User login(String username, String password) {
        User user = baseMapper.selectByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在或已禁用");
        }
        if (!password.equals(user.getPasswordHash())) {
            throw new RuntimeException("密码错误");
        }
        user.setLastLoginAt(LocalDateTime.now());
        baseMapper.updateById(user);
        return user;
    }

    @Override
    public User register(String username, String email, String password, String company) {
        User existUser = baseMapper.selectByUsername(username);
        if (existUser != null) {
            throw new RuntimeException("用户名已存在");
        }
        User existEmail = baseMapper.selectByEmail(email);
        if (existEmail != null) {
            throw new RuntimeException("邮箱已被注册");
        }
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPasswordHash(password);
        user.setCompany(company);
        user.setRole("editor");
        user.setStatus(1);
        user.setTrialEndAt(LocalDateTime.now().plusDays(7));
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        baseMapper.insert(user);
        return user;
    }
}
