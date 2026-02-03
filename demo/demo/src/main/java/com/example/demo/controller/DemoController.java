//
//package com.example.demo.controller;
//
//import com.example.demo.dto.UserDTO;
//import com.example.demo.model.User;
//import com.example.demo.service.DemoService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//public class DemoController {
//
//    private final DemoService demoService;
//
//    public DemoController(DemoService demoService) {
//        this.demoService = demoService;
//    }
//
//    @GetMapping("/greet")
//    public String greeting() {
//        return "welcome";
//    }
//
//    // CREATE
//    @PostMapping("/users")
//    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO user) {
//        return ResponseEntity
//                .status(HttpStatus.CREATED)
//                .body(demoService.createUser(user));
//    }
//
//    // GET ALL
//    @GetMapping("/users")
//    public ResponseEntity<List<User>> getAllUsers() {
//        return ResponseEntity.ok(demoService.getAllUsers());
//    }
//
//    // GET BY ID
//    @GetMapping("/users/{id}")
//    public ResponseEntity<User> getUserById(@PathVariable Long id) {
//        return ResponseEntity.ok(demoService.getUserById(id));
//    }
//
//    // UPDATE BY ID
//    @PutMapping("/users/{id}")
//    public ResponseEntity<UserDTO> updateUserById(
//            @PathVariable Long id,
//            @RequestBody UserDTO user) {
//          UserDTO user1=demoService.updateUser(id,user);;
//        return ResponseEntity.ok(user1);
//    }
//    @DeleteMapping("/users/{id}")
//    public ResponseEntity<?> deleteUserById(@PathVariable Long id){
//        demoService.deleteUserById(id);
//        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//    }
//    @PostMapping("/users/login")
//    public ResponseEntity<String> login(@RequestBody UserDTO userDTO) {
//
//        String token = demoService.login(
//                userDTO.getEmail(),
//                userDTO.getPassword()
//        );
//
//        return ResponseEntity.ok(token);
//    }
//
//
//
//}
//package com.example.demo.controller;
//
//import com.example.demo.dto.UserDTO;
//import com.example.demo.model.User;
//import com.example.demo.service.DemoService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//public class DemoController {
//
//   private  DemoService demoService;
//  public DemoController (DemoService demoService){
//
//      this.demoService = demoService;
//  }
////  @GetMapping("/users")
////  public HttpServletResponse getAllUsers(HttpServletRequest  request, HttpServletResponse response){
////      System.out.println(request.getMethod());
////      //List<UserDTO>  users = demoService.getAllUsers();
////      return response;
////  }
//@GetMapping("/users")
//public List<User> getAllUsers() {
//    return demoService.getAllUsers();
//}
//    @GetMapping("/greet")
//    public String greeting(){
//
//        return "welcome";
//    }
//
//
//@PostMapping("/users")
//public ResponseEntity<UserDTO>createUser(@RequestBody UserDTO user) {
//    UserDTO createdUser = demoService.createUser(user);
//    return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
//}
//
//
//}
//package com.example.demo.controller;
//
//import com.example.demo.dto.UserDTO;
//import com.example.demo.model.User;
//import com.example.demo.service.DemoService;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api")
//public class DemoController{
//
//    private final DemoService demoService;
//
//    public DemoController(DemoService demoService) {
//
//        this.demoService = demoService;
//
//    }
//
//    @GetMapping("/greet")
//    public String greeting(){
//
//        return "welcome";
//    }
//
//
//
//    @PostMapping("/users")
//    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO user) {
//        UserDTO createdUser = demoService.createUser(user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
//    }
//    @GetMapping("/users")
//
//    public ResponseEntity<List<User>> getAllusers(){
//        List<User> users = demoService.getAlluser();
//        return ResponseEntity.status(HttpStatus.FOUND).body(users);
//    }
//    @GetMapping("/users/{id}")
//
//    public ResponseEntity<Optional<User>> getuserById(@PathVariable  Long id){
//        Optional<User> users = demoService.getById(id);
//        return ResponseEntity.status(HttpStatus.FOUND).body(users);
//    }
//    @PutMapping("/users/{id}")
//    public ResponseEntity<UserDTO> updateUserById(@PathVariable Long id, @RequestBody UserDTO userDTO) {
//
//        UserDTO updatedUser = demoService.updateUserById(id, userDTO);
//        return ResponseEntity.ok(updatedUser);
//    }
//
//
package com.example.demo.controller;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;
import com.example.demo.service.DemoService;
import com.example.demo.utility.JwtToken;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping("/greet")
    public String greeting() {
        return "Welcome!";
    }

    @PostMapping("/users")
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO) {
        UserDTO createdUser = demoService.createUser(userDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = demoService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = demoService.getById(id);
        return ResponseEntity.ok(user);
    }

    //
//    @PutMapping("/users/{id}")
//    public ResponseEntity<UserDTO> updateUserById(@PathVariable Long id, @RequestBody UserDTO userDTO) {
//        UserDTO updatedUser = demoService.updateUserById(id, userDTO);
//        return ResponseEntity.ok(updatedUser);
    @PutMapping("/users/{id}")
    public ResponseEntity<UserDTO> updateUserById(@PathVariable Long id, @RequestBody UserDTO user) {
        UserDTO user1 = demoService.updateUser(id, user);
        return ResponseEntity.ok(user1);
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(HttpServletResponse response){
        String token = JwtToken.generateToken(1,"user@gmail.com");
        Cookie cookie=new Cookie("jwt",token);
        cookie.setHttpOnly(true);
        cookie.setHttpOnly(false);
        cookie.setPath("/");
        cookie.setMaxAge(60*60*1000);
        response.addCookie(cookie);
        return ResponseEntity.ok("login successfully");
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUserById(@PathVariable Long id) {
        demoService.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }



}
