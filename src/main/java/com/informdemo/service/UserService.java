package com.informdemo.service;

import com.informdemo.dto.UserRequest;
import com.informdemo.entity.User;
import java.util.List;

public interface UserService {
    User create(UserRequest request);
    List<User> findAll();
    User findById(Long id);
    User update(Long id, UserRequest request);
    void delete(Long id);
    List<User> search(String name);
}
