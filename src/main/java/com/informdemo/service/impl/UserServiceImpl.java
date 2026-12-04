package com.informdemo.service.impl;

import com.informdemo.dto.UserRequest;
import com.informdemo.entity.User;
import com.informdemo.exception.ResourceNotFoundException;
import com.informdemo.repository.UserRepository;
import com.informdemo.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository repository;
    public UserServiceImpl(UserRepository repository) { this.repository = repository; }

    public User create(UserRequest r) {
        if (repository.existsByEmail(r.email())) throw new IllegalArgumentException("Email is already registered");
        User user = new User(); apply(user, r); return repository.save(user);
    }
    @Transactional(readOnly = true)
    public List<User> findAll() { return repository.findAll(); }
    @Transactional(readOnly = true)
    public User findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public User update(Long id, UserRequest r) {
        User user = findById(id);
        if (repository.existsByEmailAndIdNot(r.email(), id)) throw new IllegalArgumentException("Email is already registered");
        apply(user, r); return repository.save(user);
    }

    public void delete(Long id) { repository.delete(findById(id)); }
    @Transactional(readOnly = true)
    public List<User> search(String name) {
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    private void apply(User u, UserRequest r) {
        u.setFirstName(r.firstName()); u.setLastName(r.lastName()); u.setEmail(r.email());
        u.setPhone(r.phone()); u.setAge(r.age()); u.setAddress(r.address());
    }
}
