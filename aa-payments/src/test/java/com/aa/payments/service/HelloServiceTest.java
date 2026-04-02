package com.aa.payments.service;

import com.aa.payments.model.UserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HelloServiceTest {

    private HelloService helloService;

    @BeforeEach
    void setUp() {
        helloService = new HelloService();
    }

    @Test
    @DisplayName("greet(null) returns 'Hello World' message")
    void greet_nullName_returnsHelloWorld() {
        UserResponse response = helloService.greet(null);
        assertNotNull(response);
        assertEquals("Hello World", response.getMessage());
        assertNotNull(response.getUser());
    }

    @Test
    @DisplayName("greet(blank) returns 'Hello World' message")
    void greet_blankName_returnsHelloWorld() {
        UserResponse response = helloService.greet("   ");
        assertNotNull(response);
        assertEquals("Hello World", response.getMessage());
    }

    @Test
    @DisplayName("greet('Joe') returns 'Hello Joe' and known user details")
    void greet_knownName_returnsCorrectGreetingAndUser() {
        UserResponse response = helloService.greet("Joe");
        assertNotNull(response);
        assertEquals("Hello Joe", response.getMessage());
        assertNotNull(response.getUser());
        assertEquals("Joe Smith", response.getUser().getName());
        assertEquals("jsmith", response.getUser().getUsername());
        assertEquals("joe.smith@example.com", response.getUser().getEmail());
    }

    @Test
    @DisplayName("greet is case-insensitive for known names")
    void greet_caseInsensitive() {
        UserResponse lower = helloService.greet("joe");
        UserResponse upper = helloService.greet("JOE");
        UserResponse mixed = helloService.greet("JoE");

        assertEquals(lower.getUser().getName(), upper.getUser().getName());
        assertEquals(lower.getUser().getName(), mixed.getUser().getName());
    }

    @Test
    @DisplayName("greet with unknown name creates placeholder user")
    void greet_unknownName_returnsPlaceholderUser() {
        UserResponse response = helloService.greet("Zaphod");
        assertNotNull(response);
        assertEquals("Hello Zaphod", response.getMessage());
        assertNotNull(response.getUser());
        assertEquals("Zaphod", response.getUser().getName());
        assertTrue(response.getUser().getEmail().contains("zaphod"));
    }

    @Test
    @DisplayName("greet('Jane') returns correct known user")
    void greet_jane_returnsCorrectUser() {
        UserResponse response = helloService.greet("Jane");
        assertEquals("Hello Jane", response.getMessage());
        assertEquals("Jane Doe", response.getUser().getName());
        assertEquals("jdoe", response.getUser().getUsername());
    }

    @Test
    @DisplayName("greet always returns non-null user with all fields")
    void greet_allFieldsPopulated() {
        UserResponse response = helloService.greet("Alice");
        assertNotNull(response.getUser().getId());
        assertNotNull(response.getUser().getName());
        assertNotNull(response.getUser().getUsername());
        assertNotNull(response.getUser().getEmail());
        assertNotNull(response.getUser().getAddress());
        assertNotNull(response.getUser().getPhone());
    }
}
