package be.pxl.research.api.controller;

import be.pxl.research.api.request.CreateUserRequest;
import be.pxl.research.api.request.DeleteUserRequest;
import be.pxl.research.api.request.LoginUserRequest;
import be.pxl.research.api.response.UserDTO;
import be.pxl.research.api.response.LoginUserDTO;
import be.pxl.research.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        UserDTO userDTO = userService.createUser(createUserRequest);
        return ResponseEntity.ok(userDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginUserDTO> loginUser(@RequestBody LoginUserRequest loginUserRequest) {
        LoginUserDTO loginUserDTO = userService.loginUser(loginUserRequest);
        return ResponseEntity.ok(loginUserDTO);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeUser(@RequestBody DeleteUserRequest deleteUserRequest) {
        userService.removeUser(deleteUserRequest);
        return ResponseEntity.ok().build();
    }

}
