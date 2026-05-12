package com.udemycourse.springboot.lab11.Service;


import com.udemycourse.springboot.lab11.Api.ApiException;
import com.udemycourse.springboot.lab11.Model.User;
import com.udemycourse.springboot.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


   // Get
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }


    // ADD
    public void addUser(User user) {
        userRepository.save(user);
    }


   // Update
   public void updateUser(Integer userId, User user) {
       User oldUser = userRepository.findUserByUserId(userId);
       if (oldUser == null) {
           throw new ApiException("User not found");
       }
       oldUser.setUsername(user.getUsername());
       oldUser.setPassword(user.getPassword());
       oldUser.setEmail(user.getEmail());
       oldUser.setRegistrationDate(user.getRegistrationDate());
       userRepository.save(oldUser);
   }

    // DELETE
    public void deleteUser(Integer userId) {
        User user = userRepository.findUserByUserId(userId);
        if (user == null) {
            throw new ApiException("User not found");
        }
        userRepository.delete(user);
    }

    // Extra: Get users registered after specific date
    public List<User> getUsersRegisteredAfter(LocalDate date) {
        List<User> users = userRepository.findUsersByRegistrationDateAfter(date);
        if (users.isEmpty()) {
            throw new ApiException("No users found");
        }
        return users;

    }



}
