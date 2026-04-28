package com.example.Securenotes_springboot.service;

import com.example.Securenotes_springboot.model.User;
import com.example.Securenotes_springboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public String registerUser(String username, String password){

        Optional<User> existingUser = userRepository.findByUsername(username);
        if (existingUser.isPresent()){
            return "Det finns redan en användare med det namnet";
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
        userRepository.save(user);
        return "Användare registrerad";
    }
    public Optional<User> loginUser(String username, String password){
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent() && passwordEncoder.matches(password, user.get().getPassword())){
            return user;
        }
        return Optional.empty();
    }
    public String changePassword(User user, String oldpassword, String newPassword){
        if (!passwordEncoder.matches(oldpassword, user.getPassword())){
            return "Fel lösenord. lösenordet har ej ändrats";
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return "Lösenordet har ändrats";
    }
}
