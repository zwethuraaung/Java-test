package com.example.app;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void registerUser_createsUser() {
        UserService service = new UserService();

        service.registerUser("Alice", "alice@example.com", 21, false, "0123456789");

        List<User> users = service.getAllUsers();
        assertEquals(1, users.size());
        assertEquals("alice@example.com", users.get(0).getEmail());
    }

    @Test
    void findUserByEmail_returnsNullForMissingUser() {
        UserService service = new UserService();

        User result = service.findUserByEmail("missing@example.com");

        assertNull(result);
    }
}
