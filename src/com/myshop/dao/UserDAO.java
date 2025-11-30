package com.myshop.dao;

import com.myshop.model.User;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    private List<User> users = new ArrayList<>();

    public UserDAO() {
        users.add(new User("U001", "admin", "Admin", "Quản lý"));
        users.add(new User("U002", "nv1", "Nguyễn Cao Dat", "Nhân viên"));
    }

    public User checkLogin(String username) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) return u;
        }
        return null;
    }

    public List<User> getAll() { return users; }
}
