package com.example.geooptimizesystem.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.geooptimizesystem.entity.*;

import java.util.List;

public interface UserService extends IService<User> {

    User login(String username, String password);

    User register(String username, String email, String password, String company);
}
