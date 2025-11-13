package com.example.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Basic tests for the UserService.
 */
public class UserServiceTest {

    @Test
    public void testRegisterUserAddsUser() {
        UserService service = new UserService();
        service.registerUser("Bob", "bob@example.com");
        assertEquals(1, service.getAllUsers().size(), "User count should be 1 after registration");
    }
}