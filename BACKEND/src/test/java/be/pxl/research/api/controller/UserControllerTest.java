package be.pxl.research.api.controller;

import be.pxl.research.api.controller.UserController;
import be.pxl.research.api.request.CreateUserRequest;
import be.pxl.research.api.request.DeleteUserRequest;
import be.pxl.research.api.request.LoginUserRequest;
import be.pxl.research.api.response.UserDTO;
import be.pxl.research.api.response.LoginUserDTO;
import be.pxl.research.domain.UserRole;
import be.pxl.research.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.util.UUID;

class UserControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
    }

    @Test
    void testLoginUser_Success() throws Exception {
        LoginUserRequest request = new LoginUserRequest();
        request.setEmail("test@example.com");
        request.setPassword("password");

        LoginUserDTO loginUserDTO = new LoginUserDTO(UUID.randomUUID(), "test@example.com", "testuser", UserRole.ADMIN, "jwtToken");

        when(userService.loginUser(any(LoginUserRequest.class))).thenReturn(loginUserDTO);

        mockMvc.perform(post("/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"test@example.com\",\"password\":\"password\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("test@example.com"))
                .andExpect(jsonPath("$.username").value("testuser"))
                .andExpect(jsonPath("$.token").value("jwtToken"));
    }



    @Test
    void testCreateUser_Success() throws Exception {
        CreateUserRequest request = new CreateUserRequest();
        request.setEmail("newuser@example.com");
        request.setPassword("password");
        request.setUsername("newuser");
        request.setRole(UserRole.ADMIN); // Ensure role is set

        UserDTO userDTO = new UserDTO(UUID.randomUUID(), "newuser@example.com", "newuser", UserRole.ADMIN);

        when(userService.createUser(any(CreateUserRequest.class))).thenReturn(userDTO);

        mockMvc.perform(post("/users/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"newuser@example.com\",\"password\":\"password\",\"username\":\"newuser\",\"role\":\"ADMIN\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("newuser@example.com"))
                .andExpect(jsonPath("$.username").value("newuser"))
                .andExpect(jsonPath("$.role").value(UserRole.ADMIN.toString()));
    }

    @Test
    void testCreateUser_InvalidData() throws Exception {
        mockMvc.perform(post("/users/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"\",\"password\":\"\",\"username\":\"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testRemoveUser_Success() throws Exception {
        DeleteUserRequest request = new DeleteUserRequest();
        request.setEmail("removeuser@example.com");

        mockMvc.perform(delete("/users/remove")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"removeuser@example.com\"}"))
                .andExpect(status().isOk());
    }

}