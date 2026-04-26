package com.example.blogApplication.service;


import com.example.blogApplication.model.User;
import com.example.blogApplication.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserService {


private final UserRepository userRepository;
private final PasswordEncoder passwordEncoder;


public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
this.userRepository = userRepository;
this.passwordEncoder = passwordEncoder;
}


public User register(User user) {
user.setPassword(passwordEncoder.encode(user.getPassword()));
return userRepository.save(user);
}


public boolean usernameExists(String username) {
return userRepository.findByUsername(username).isPresent();
}


public boolean emailExists(String email) {
return userRepository.findByEmail(email).isPresent();
}
}