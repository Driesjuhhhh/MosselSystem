package be.pxl.research.service;

import be.pxl.research.api.request.CreateUserRequest;
import be.pxl.research.api.request.DeleteUserRequest;
import be.pxl.research.api.request.LoginUserRequest;
import be.pxl.research.api.response.UserDTO;
import be.pxl.research.api.response.LoginUserDTO;
import be.pxl.research.domain.User;
import be.pxl.research.exceptions.CreateUserException;
import be.pxl.research.exceptions.LoginException;
import be.pxl.research.repository.UserRepository;
import be.pxl.research.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UserDTO createUser(CreateUserRequest createUserRequest) {
        if (userRepository.findByEmail(createUserRequest.getEmail()) != null) {
            throw new CreateUserException("Gebruiker met dit e-mailadres bestaat al");
        }
        // Hash the password before saving the user
        String hashedPassword = passwordEncoder.encode(createUserRequest.getPassword());
        User user = new User(null, createUserRequest.getEmail(), hashedPassword, createUserRequest.getUsername(), createUserRequest.getRole());
        user = userRepository.save(user);
        return new UserDTO(user.getId(), user.getEmail(), user.getUsername(), user.getRole());
    }

    public LoginUserDTO loginUser(LoginUserRequest loginUserRequest) {
        User user = userRepository.findByEmail(loginUserRequest.getEmail());
        // Verify the password using BCryptPasswordEncoder
        if (user != null && passwordEncoder.matches(loginUserRequest.getPassword(), user.getPassword())) {
            String token = JwtUtil.generateToken(user.getId(), user.getEmail(), user.getUsername(), user.getRole().name());
            return new LoginUserDTO(user.getId(), user.getEmail(), user.getUsername(), user.getRole(), token);
        } else {
            throw new LoginException("Ongeldig e-mailadres of wachtwoord");
        }
    }

    public void removeUser(DeleteUserRequest deleteUserRequest) {
        User user = userRepository.findByEmail(deleteUserRequest.getEmail());
        if (user != null) {
            userRepository.delete(user);
        }
    }
}
