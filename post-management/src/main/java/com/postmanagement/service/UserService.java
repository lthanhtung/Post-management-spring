package com.postmanagement.service;

import com.postmanagement.model.User;
import com.postmanagement.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;



    public List<User> getAllUser(){
        return this.userRepository.findAll();
    }

    public User findUserByEmail(String email){
        return this.userRepository.findByEmail(email);
    }

    public User findUserById(long id){
        Optional<User> user = this.userRepository.findById(id);
        return user.get();
    }

    public boolean isEmailExist(String email){
        return this.userRepository.existsByEmail(email);
    }

    public void CreateUser(User user){


        String PasswordDefault = this.passwordEncoder.encode(user.getPassword());
        user.setPassword(PasswordDefault);

        this.userRepository.save(user);
    }

    public void updateUser(User user){
        User UserInDB = findUserById(user.getId());

        if (UserInDB !=null){
            UserInDB.setUserName(user.getUserName());
            UserInDB.setEmail(user.getEmail());
            UserInDB.setRole(user.getRole());
            this.userRepository.save(UserInDB);
        }

    }

    public void deleteUser(long id){
        this.userRepository.deleteById(id);
    }

    public void RegisterUser(User userInput){
        //Set Role User và hash password
        userInput.setRole("USER");
        String HashPassword = passwordEncoder.encode(userInput.getPassword());
        userInput.setPassword(HashPassword);

        this.userRepository.save(userInput);


    }


}
