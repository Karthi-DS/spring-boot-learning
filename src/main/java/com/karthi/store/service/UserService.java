package com.karthi.store.service;

import com.karthi.store.model.User;
import com.karthi.store.model.UserPrincipal;
import com.karthi.store.repo.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.*;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(8);

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        System.out.println("USERNAME RECEIVED: " + username);

        try {
            User user = userRepository.findByUsername(username);

            System.out.println("QUERY COMPLETED");

            if (user == null) {
                System.out.println("USER NOT FOUND");
                throw new UsernameNotFoundException("User is not found");
            }

            System.out.println("USER FOUND: " + user.getUsername());
            System.out.println("PASSWORD FROM DB: " + user.getPassword());

            return new UserPrincipal(user);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public List<User> getAll(){
        return this.userRepository.findAll();
    }

    public String createUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        this.userRepository.save(user);
        return "User saved successfully";
    }

    public String updateUser(Integer id, String name){
        User updatedUser = this.userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found.."));
        updatedUser.setUsername(name);
        this.userRepository.save(updatedUser);

        return "User updated successfully";
    }
}
