package in.guvi.chatting.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException.BadRequest;

import in.guvi.chatting.services.User;
import in.guvi.chatting.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin("*")
public class UserController {


    @Autowired
    UserService userService;
    
    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getSingleUser(@PathVariable(required = true) Integer userId) {
        User existingUser = userService.getUserById(userId);
        if(existingUser != null)
            return ResponseEntity.status(HttpStatus.OK).body(existingUser);
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not exist");
        }
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody(required = true) User user) {
        String response = userService.createUser(user);
        if(response.equals("User already exist")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser(@RequestParam(required = true) Integer userId) {
        if(userId == null) return ResponseEntity.status(HttpStatus.OK).body("Required parameter missing");
        String response = userService.deleteUser(userId);
        return ResponseEntity.ok().body(response);
    }
    
}
