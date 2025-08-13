package com.example.dao;

import java.util.List;
import com.example.model.User;

public interface UserDao {
    List<User> list();
    void save(User user);
    void update(User user);
    void delete(int id);
    User get(int id);
}
