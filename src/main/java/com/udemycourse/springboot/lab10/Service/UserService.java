package com.udemycourse.springboot.lab10.Service;


import com.udemycourse.springboot.lab10.Api.ApiException;
import com.udemycourse.springboot.lab10.Model.User;
import com.udemycourse.springboot.lab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

// Get All User
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

//Add user
    public void addUser(User user) {
        userRepository.save(user);
    }


// Update user
   public void updateUser(Integer id, User user) {
    User oldUser = userRepository.findUserById(id);


       if (oldUser == null) {
        throw new ApiException("User not found");
    }
       oldUser.setName(user.getName());
       oldUser.setEmail(user.getEmail());
       oldUser.setPassword(user.getPassword());
       oldUser.setAge(user.getAge());
       oldUser.setRole(user.getRole());
       userRepository.save(oldUser);

   }

    // Delete user
    public void deleteUser(Integer id) {

        User user = userRepository.findUserById(id);

        if (user == null) {
            throw new ApiException("User not found");
        }

        userRepository.delete(user);
    }




}
