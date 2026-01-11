package org.example.Controller;

import lombok.RequiredArgsConstructor;
import org.example.DTO.UserResponseDTO;
import org.example.Service.UserService;
import org.example.Users;
import org.example.Utils.UserMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/welcome")
    public String welcome(){
        return "Hello";
    }

    @GetMapping("/notwelcome")
    public String notWelcome(){
        return "Not Welcome";
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Integer id) {
        Users user = userService.getUserById(id);
        return user == null ? ResponseEntity.status(404).build() : ResponseEntity.ok(userMapper.toUserResponseDTO(user));
    }

    @PostMapping("/signup")
    public ResponseEntity<Users> signup (@RequestBody Users user){
        //user.setPassword(passwordEncoder.encode(user.getPassword()));
        return ResponseEntity.ok(userService.createUser(user));
    }

    @GetMapping("/testpassdown")
    public ResponseEntity<String> passDownTest(@RequestHeader("X-Username") String username){
        System.out.println(username);
        return ResponseEntity.ok(username);
    }
    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable String email){
        Users user = userService.getUserByEmail(email);
        return user == null ? ResponseEntity.status(404).build() : ResponseEntity.ok(userMapper.toUserResponseDTO(user));
    }
    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getMeInfo(@RequestHeader("X-Username") String username){
        Users user = userService.getUserByEmail(username);
        return user == null ? ResponseEntity.status(404).build() : ResponseEntity.ok(userMapper.toUserResponseDTO(user));
    }
}
