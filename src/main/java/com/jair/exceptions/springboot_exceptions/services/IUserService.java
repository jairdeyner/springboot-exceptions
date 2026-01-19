package com.jair.exceptions.springboot_exceptions.services;

import java.util.List;
import java.util.Optional;

import com.jair.exceptions.springboot_exceptions.models.domain.User;

public interface IUserService {
    public Optional<User> findById(Long id);

    public List<User> findAll();
}
