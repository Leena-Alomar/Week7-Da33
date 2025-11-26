package com.example.user_system.Controller;

import com.example.user_system.API.ApiResponse;
import com.example.user_system.Model.User;
import com.example.user_system.Repository.UserRepository;
import com.example.user_system.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUser(){
        return ResponseEntity.status(200).body(userService.getAlluser());

    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User Is added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,@RequestBody @Valid  User user,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated= userService.updateUser(id,user);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("User Is Updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User Is not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        boolean isDelted= userService.deleteUser(id);
        if(isDelted){
            return ResponseEntity.status(200).body(new ApiResponse("User Is delted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("User Is not found"));
    }

    @GetMapping("/get/user/{email}")
    public ResponseEntity<?> getUserByID(@PathVariable String email){
        return ResponseEntity.status(200).body(userRepository.findUserByEmailI(email));
    }
    @GetMapping("/get/role/{role}")
    public ResponseEntity<?> getUserByRole(@PathVariable String role){
        return ResponseEntity.status(200).body(userRepository.findUserByRole(role));
    }

    @GetMapping("/get/age/{age}")
    public ResponseEntity<?> getUserByage(@PathVariable Integer age){
        return ResponseEntity.status(200).body(userRepository.findUserByAge(age));
    }
    @GetMapping("/get/check/{password}/{username}")
    public ResponseEntity<?> CheckPasswordUsername(@PathVariable String username,@PathVariable String password){
        return ResponseEntity.status(200).body(userRepository.findUserByPasswordUsername(username,password));

    }

}
