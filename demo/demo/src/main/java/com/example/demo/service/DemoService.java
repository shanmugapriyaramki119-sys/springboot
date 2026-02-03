//
//package com.example.demo.service;
//
//import com.example.demo.dto.UserDTO;
//import com.example.demo.model.User;
//import com.example.demo.repository.UserRepository;
//import com.example.demo.utility.JwtToken;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class DemoService {
//
//    private final UserRepository userRepository;
//
//    public DemoService(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    // CREATE
//    public UserDTO createUser(UserDTO dto) {
//        User user = new User();
//        user.setName(dto.getName());
//        user.setEmail(dto.getEmail());
//        user.setPassword(dto.getPassword());
//
//        userRepository.save(user);
//        return dto;
//    }
//
//    // GET ALL
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//
//    // GET BY ID
//    public User getUserById(Long id) {
//        return userRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//    }
//
//    // UPDATE BY ID
//    public UserDTO updateUser(Long id, UserDTO user) {
//        User existingUser = getUserById(id);
//
//        existingUser.setName(user.getName());
//        existingUser.setEmail(user.getEmail());
//        existingUser.setPassword(user.getPassword());
//        userRepository.save(existingUser);
//
//        return user;
//
//    }
//
//    public void deleteUserById(Long id) {
//        if(userRepository.existsById(id)){
//            userRepository.deleteById(id);
//        }
//        else{
//            throw new RuntimeException("User not found");
//        }
//    }
//    public String login(String email, String password) {
//
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
//
//        if (!user.getPassword().equals(password)) {
//            throw new RuntimeException("Invalid email or password");
//        }
//
//        return JwtToken.generateToken(
//                user.getId().intValue(),
//                user.getEmail()
//        );
//    }
//
//    public User getById(Long id) {
//    }
//}
//package com.example.demo.service;
//import com.example.demo.dto.UserDTO;
//import com.example.demo.model.User;
//import com.example.demo.repository.UserRepository;
//import org.springframework.stereotype.Component;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//public class DemoService {
//    private UserRepository userRepository;
//    public DemoService(UserRepository userRepository){
//
//        this.userRepository=userRepository;
//    }
//   List<UserDTO> users = new ArrayList<>();
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//
//    public UserDTO createUser(UserDTO user){
//        User user1=new User();
//        user1.setName(user.getName());
//        user1.setEmail(user.getEmail());
//        user1.setPassword(user.getPassword());
//         userRepository.save(user1);
//         return user;
//    }
//}
//package com.example.demo.service;
//
//
//import com.example.demo.dto.UserDTO;
//import com.example.demo.dto.UserResponseDTO;
//import com.example.demo.model.User;
//import com.example.demo.repository.UserRepository;
//import org.springframework.stereotype.Component;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Component
//public class DemoService {
//    private UserRepository userRepository;
//
//    public DemoService(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    //List<UserDTO> users = new ArrayList<>();
////    public List<UserDTO> getAllUsers(){
////
////        return users;
////    }
//    public UserDTO createUser(UserDTO userDTO) {
//
//
//        User user = new User();
//        user.setName(userDTO.getName());
//        user.setEmail(userDTO.getEmail());
//        user.setPassword(userDTO.getPassword());
//
//
//        userRepository.save(user);
//
//        return userDTO;
//    }
//
//    public List<User> getAlluser() {
//        List<User> list = userRepository.findAll();
//
//        return list;
//    }
//
//    public Optional<User> getById(Long id) {
//        Optional<User> list = userRepository.findById(id);
//
//        return list;
//    }
//
//    public UserDTO updateUserById(Long id, UserDTO userDTO) {
//    }
//}
package com.example.demo.service;

import com.example.demo.dto.UserDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DemoService {

    private final UserRepository userRepository;

    public DemoService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO createUser(UserDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        userRepository.save(user);

        return dto;
    }
    //GETALL
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    //GETBY ID
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
    }

    // UPDATE user by ID
    public UserDTO updateUser(Long id, UserDTO user) {
        User existingUser =getById(id);
        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());
        userRepository.save(existingUser);

        return  user;
    }

    public void deleteUserById(Long id) {
        if(userRepository.existsById(id)){
            userRepository.deleteById(id);
        }
        else{
            throw new RuntimeException("User not  found");
        }
    }
}