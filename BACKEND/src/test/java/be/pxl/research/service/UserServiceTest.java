package be.pxl.research.service;

import be.pxl.research.api.request.LoginUserRequest;
import be.pxl.research.api.request.CreateUserRequest;
import be.pxl.research.api.request.DeleteUserRequest;
import be.pxl.research.api.response.LoginUserDTO;
import be.pxl.research.api.response.UserDTO;
import be.pxl.research.domain.User;
import be.pxl.research.domain.UserRole;
import be.pxl.research.exceptions.LoginException;
import be.pxl.research.exceptions.CreateUserException;
import be.pxl.research.repository.UserRepository;
import be.pxl.research.service.UserService;
import be.pxl.research.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.UUID;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testLoginUser_Success() {
        LoginUserRequest request = new LoginUserRequest();
        request.setEmail("test@example.com");
        request.setPassword("password");

        User user = new User(UUID.randomUUID(), "test@example.com", "hashedPassword", "testuser", UserRole.ADMIN);

        when(userRepository.findByEmail(request.getEmail())).thenReturn(user);
        when(passwordEncoder.matches(request.getPassword(), user.getPassword())).thenReturn(true);

        try (MockedStatic<JwtUtil> mockedJwtUtil = Mockito.mockStatic(JwtUtil.class)) {
            mockedJwtUtil.when(() -> JwtUtil.generateToken(user.getId(), user.getEmail(), user.getUsername(),
                    user.getRole().name())).thenReturn("jwtToken");

            LoginUserDTO loginUserDTO = userService.loginUser(request);

            assertNotNull(loginUserDTO);
            assertEquals(user.getEmail(), loginUserDTO.getEmail());
            assertEquals(user.getUsername(), loginUserDTO.getUsername());
            assertEquals("jwtToken", loginUserDTO.getToken());
        }
    }

    @Test
    void testLoginUser_InvalidPassword() {
        LoginUserRequest request = new LoginUserRequest();
        request.setEmail("test@example.com");
        request.setPassword("wrongPassword");

        User user = new User(UUID.randomUUID(), "test@example.com", "hashedPassword", "testuser", UserRole.ADMIN);

        when(userRepository.findByEmail(request.getEmail())).thenReturn(user);
        when(passwordEncoder.matches(request.getPassword(), user.getPassword())).thenReturn(false);

        assertThrows(LoginException.class, () -> userService.loginUser(request));
    }

    @Test
    void testLoginUser_UserNotFound() {
        LoginUserRequest request = new LoginUserRequest();
        request.setEmail("nonexistent@example.com");
        request.setPassword("password");

        when(userRepository.findByEmail(request.getEmail())).thenReturn(null);

        assertThrows(LoginException.class, () -> userService.loginUser(request));
    }

    @Test
    void testCreateUser_Success() {
        CreateUserRequest request = new CreateUserRequest();
        request.setEmail("newuser@example.com");
        request.setPassword("password");
        request.setUsername("newuser");
        request.setRole(UserRole.ADMIN);

        User user = new User(UUID.randomUUID(), request.getEmail(), "hashedPassword", request.getUsername(), request.getRole());

        when(userRepository.findByEmail(request.getEmail())).thenReturn(null);
        when(passwordEncoder.encode(request.getPassword())).thenReturn("hashedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);

        UserDTO userDTO = userService.createUser(request);

        assertNotNull(userDTO);
        assertEquals(request.getEmail(), userDTO.getEmail());
        assertEquals(request.getUsername(), userDTO.getUsername());
        assertEquals(request.getRole(), userDTO.getRole());
    }

    @Test
    void testCreateUser_UserAlreadyExists() {
        CreateUserRequest request = new CreateUserRequest();
        request.setEmail("existinguser@example.com");
        request.setPassword("password");
        request.setUsername("existinguser");
        request.setRole(UserRole.ADMIN);

        when(userRepository.findByEmail(request.getEmail())).thenReturn(new User());

        assertThrows(CreateUserException.class, () -> userService.createUser(request));
    }

    @Test
    void testRemoveUser_Success() {
        DeleteUserRequest request = new DeleteUserRequest();
        request.setEmail("user@example.com");

        User user = new User(UUID.randomUUID(), request.getEmail(), "hashedPassword", "username", UserRole.ADMIN);

        when(userRepository.findByEmail(request.getEmail())).thenReturn(user);

        userService.removeUser(request);

        Mockito.verify(userRepository, Mockito.times(1)).delete(user);
    }

    @Test
    void testRemoveUser_UserNotFound() {
        DeleteUserRequest request = new DeleteUserRequest();
        request.setEmail("nonexistent@example.com");

        when(userRepository.findByEmail(request.getEmail())).thenReturn(null);

        userService.removeUser(request);

        Mockito.verify(userRepository, Mockito.never()).delete(any(User.class));
    }
}