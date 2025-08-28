package com.user.service;

import com.user.entity.User;
import com.user.repository.UserRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;


@Service
public class UserService {


    private final UserRepository repo;


    public UserService(UserRepository repo) { this.repo = repo; }


    public User create(User user) { return repo.save(user); }
    public List<User> listAll() { return repo.findAll(); }
    public Optional<User> findById(Long id) { return repo.findById(id); }
    public void delete(Long id) { repo.deleteById(id); }
}