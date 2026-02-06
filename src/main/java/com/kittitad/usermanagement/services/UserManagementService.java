package com.kittitad.usermanagement.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kittitad.usermanagement.models.User;
import com.kittitad.usermanagement.repositories.UserRepository;

@Service
public class UserManagementService {
    @Autowired
    private UserRepository userRepository;

    public UserManagementService() {
    }

    public List<User> findAllUsers() {
        List<User> users = new ArrayList<>();

        userRepository.findAll().forEach(user -> {
            users.add(user);
        });

        return users;
    }

    public List<User> findUserById(Long Id) {
        List<User> users = new ArrayList<>();

        userRepository.findById(Id).ifPresent(user -> {
            users.add(user);
        });

        if (users.isEmpty()) {
            return null;
        }

        return users;
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(Long Id, User user) {
        Optional<User> existingUserOpt = userRepository.findById(Id);
        
        if (existingUserOpt.isPresent()) {
            User existingUser = existingUserOpt.get();
            existingUser.setName(user.getName());
            existingUser.setUsername(user.getUsername());
            existingUser.setEmail(user.getEmail());

            return userRepository.save(existingUser);
        } else {
            return null;
        }
    }

    public void deleteUserById(Long Id) {
        userRepository.findById(Id).ifPresentOrElse(user -> userRepository.deleteById(Id), () -> {
            throw new IllegalArgumentException("User with ID " + Id + " does not exist.");
        });
    }

}
