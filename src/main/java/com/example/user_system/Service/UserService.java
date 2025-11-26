package com.example.user_system.Service;

import com.example.user_system.Model.User;
import com.example.user_system.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public List<User> getAlluser(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public boolean updateUser(Integer id,User user){
        User oldUser=userRepository.findUserById(id);
        if(oldUser==null){
            return false;
        }
        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());

        userRepository.save(user);
        return true;
    }


    public boolean deleteUser(Integer id){
        User user=userRepository.findUserById(id);
        if(user==null){
            return false;
        }
        userRepository.delete(user);
        return true;
    }


}
