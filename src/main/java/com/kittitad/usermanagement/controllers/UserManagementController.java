package com.kittitad.usermanagement.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.kittitad.usermanagement.models.User;
import com.kittitad.usermanagement.services.UserManagementService;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class UserManagementController {

    @Autowired
    UserManagementService userManagementService;
    
    @GetMapping("/users")
    @ResponseBody
    public ResponseEntity<List<User>> getUsers() {
        List<User> users = new ArrayList<>();

        users = userManagementService.findAllUsers();

        return new ResponseEntity<List<User>>(users, HttpStatus.OK);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable String userId) {
        List<User> users = new ArrayList<>();

        users = userManagementService.findUserById(Long.parseLong(userId));
        if (users == null || users.isEmpty()) {
            return new ResponseEntity<User>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<User>(users.get(0), HttpStatus.OK);
    }
    
    
    @PostMapping("/users")
    @ResponseBody
    public ResponseEntity<User> createUser(@RequestBody User entity) {
        if (entity.getName() == null || entity.getUsername() == null || entity.getEmail() == null) {
            return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
        }

        User savedUser = userManagementService.saveUser(entity);
        
        return new ResponseEntity<User>(savedUser, HttpStatus.CREATED);
    }
    
    @PutMapping("/users/{userId}")
    @ResponseBody
    public ResponseEntity<User> putMethodName(@PathVariable String userId, @RequestBody User entity) {
        if (entity.getName() == null || entity.getUsername() == null || entity.getEmail() == null) {
            return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
        }

        User updatedUser = userManagementService.updateUser(Long.parseLong(userId), entity);
        
        return new ResponseEntity<User>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("/users/{userId}")
    @ResponseBody
    public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
        try {
            userManagementService.deleteUserById(Long.parseLong(userId));
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<Void>(HttpStatus.NOT_FOUND);
        }
        
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
    
}
