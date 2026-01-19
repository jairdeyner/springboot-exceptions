package com.jair.exceptions.springboot_exceptions.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.jair.exceptions.springboot_exceptions.models.domain.User;

@Service
public class UserServiceImpl implements IUserService {

    private final List<User> users;

    public UserServiceImpl(List<User> users) {
        this.users = users;
    }

    @Override
    public Optional<User> findById(Long id) {
        return this.users.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    @Override
    public List<User> findAll() {
        return this.users;
    }

}
