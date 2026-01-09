package org.example.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.Repository.UserRepository;
import org.example.Users;
import org.example.Utils.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Users createUser(Users user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw new IllegalArgumentException("Email already in use: " + user.getEmail());
        }
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public Users getUserById(Integer id){
        return userRepository.findById(id)
                .orElse(null);
    }
    @Transactional(readOnly = true)
    public Users getUserByEmail(String email){
        return userRepository.findByEmail(email).orElseThrow(()-> new EntityNotFoundException("No User found"));
    }

    public Users updateUser(Integer id, Users usersData){
        Users users = getUserById(id);
        users.setPassword(usersData.getPassword());
        users.setEmail(usersData.getEmail());
        return userRepository.save(users);
    }

    public void deleteUser(Integer id){
        Users users = getUserById(id);
        userRepository.delete(users);
    }
    public Users checkLogin(String email, String password){
        return userRepository.findByEmail(email).orElseThrow(()-> new EntityNotFoundException("No User found"));
    }
}
