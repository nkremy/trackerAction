package com.trackerAction.services;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.trackerAction.models.User;
import com.trackerAction.repo.UserRepository;
import com.trackerAction.utils.UserAlreadyExistsException;


@Service
public class UserService {

    @Autowired
    public UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
   @Transactional
   public User registerUser(User user)throws UserAlreadyExistsException{
        Optional<User> optionalUser = userRepository.findByEmail(user.getEmail());
        if(optionalUser.isPresent()){
            throw new UserAlreadyExistsException("UserAlreadyExistsException");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
   }

   public int login(String email,String password){
        return 1;
   }
}