package com.userapi.service;

import com.userapi.model.User;
import com.userapi.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Get all users
    public List<User> getUsers(){
        return userRepository.findAll();
    }

    // Get user by ID
    public User getUserById(Long id){
        return userRepository.findById(id).orElse(null);
    }

    // Create User
    public User saveUser(User user){
        return userRepository.save(user);
    }

    // Delete User
    @Transactional
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

    // Update User
//    public User updateUser(User updatedUser){
//        Optional<User> existingUser = userRepository.findById(updatedUser.getId());
//
//        if(existingUser.isPresent()){
//            // set existing user as record to update
//            User userToUpdate = existingUser.get();
//            userToUpdate.setFirstName(updatedUser.getFirstName());
//            userToUpdate.setLastName(updatedUser.getLastName());
//            userToUpdate.setEmail(updatedUser.getEmail());
//            userToUpdate.setPassword(updatedUser.getPassword());
//            userRepository.save(userToUpdate);
//            return userToUpdate;
//
//        }
//
//        return null;
//    }

}
