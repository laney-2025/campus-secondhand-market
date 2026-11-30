package com.campus.market.service;

import com.campus.market.dao.UserDao;
import com.campus.market.entity.User;
import com.campus.market.util.BizException;

import java.sql.SQLException;

public class UserService {
    private UserDao dao = new UserDao();

    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            throw new BizException("用户名和密码不能为空");
        }
        try {
            User u = dao.findByUsername(username.trim());
            if (u != null && u.getPassword().equals(password)) {
                return u;
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("数据库访问失败", e);
        }
    }
}
