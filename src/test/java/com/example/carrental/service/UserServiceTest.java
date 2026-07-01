package com.example.carrental.service;

import com.example.carrental.model.Role;
import com.example.carrental.model.User;
import com.example.carrental.model.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository);
    }

    @Test
    void shouldReturnListOfUsers() throws SQLException {
        User user1 = new User();
        user1.setUsername("admin");

        User user2 = new User();
        user2.setUsername("root");

        List<User> expectedUsers = new ArrayList<>();
        expectedUsers.add(user1);
        expectedUsers.add(user2);

        when(userRepository.loadAllUsers()).thenReturn(expectedUsers);

        List<User> actualUsers = userService.loadAllUsers();

        assertEquals(2, actualUsers.size(), "List must contain exactly 2 users");
        assertEquals("admin", actualUsers.get(0).getUsername(), "The first user has to be the admin");

        verify(userRepository, times(1)).loadAllUsers();
    }

    @Test
    void shouldCallRepoToSaveNewUser() throws SQLException{
        User user = new User();
        user.setUsername("test");
        user.setPassword("1234");
        user.setRole(Role.EMPLOYEE);

        userService.save(user);

        verify(userRepository, times(1)).save(user);
    }

    @Test
    void shouldCallRepoToModifyThisUser() throws SQLException {
        User user = new User();
        user.setId("UUID");
        user.setUsername("12345");
        user.setRole(Role.EMPLOYEE);

        userService.modify(user);

        verify(userRepository, times(1)).modify(user);
    }

    @Test
    void shouldCallRepoToDeleteById() throws SQLException {
        String uuid = "UUID";

        userService.deleteById(uuid);

        verify(userRepository, times(1)).deleteById(uuid);
    }
}