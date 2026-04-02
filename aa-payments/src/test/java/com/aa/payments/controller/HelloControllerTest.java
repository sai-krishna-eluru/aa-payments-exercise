package com.aa.payments.controller;

import com.aa.payments.service.HelloService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.aa.payments.model.User;
import com.aa.payments.model.UserResponse;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HelloService helloService;

    @Test
    @DisplayName("GET /hello returns 200 with Hello World when no name given")
    void hello_noName_returnsHelloWorld() throws Exception {
        UserResponse mockResponse = new UserResponse(
                "Hello World",
                new User(0L, "World", "world", "hello@example.com", "Unknown", "N/A")
        );
        when(helloService.greet(null)).thenReturn(mockResponse);

        mockMvc.perform(get("/hello").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("Hello World"))
                .andExpect(jsonPath("$.user").exists())
                .andExpect(jsonPath("$.user.name").value("World"));
    }

    @Test
    @DisplayName("GET /hello?name=Joe returns 200 with Hello Joe")
    void hello_withName_returnsPersonalisedGreeting() throws Exception {
        UserResponse mockResponse = new UserResponse(
                "Hello Joe",
                new User(1L, "Joe Smith", "jsmith", "joe.smith@example.com",
                        "123 Main St, Springfield, IL 62701", "555-123-4567")
        );
        when(helloService.greet("Joe")).thenReturn(mockResponse);

        mockMvc.perform(get("/hello").param("name", "Joe").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello Joe"))
                .andExpect(jsonPath("$.user.name").value("Joe Smith"))
                .andExpect(jsonPath("$.user.username").value("jsmith"))
                .andExpect(jsonPath("$.user.email").value("joe.smith@example.com"))
                .andExpect(jsonPath("$.user.address").exists())
                .andExpect(jsonPath("$.user.phone").exists())
                .andExpect(jsonPath("$.user.id").value(1));
    }

    @Test
    @DisplayName("GET /hello?name=Jane returns 200 with Hello Jane")
    void hello_jane_returnsJaneDetails() throws Exception {
        UserResponse mockResponse = new UserResponse(
                "Hello Jane",
                new User(2L, "Jane Doe", "jdoe", "jane.doe@example.com",
                        "456 Oak Ave, Chicago, IL 60601", "555-987-6543")
        );
        when(helloService.greet("Jane")).thenReturn(mockResponse);

        mockMvc.perform(get("/hello").param("name", "Jane").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello Jane"))
                .andExpect(jsonPath("$.user.username").value("jdoe"));
    }

    @Test
    @DisplayName("GET /hello response contains all required User fields")
    void hello_responseContainsAllUserFields() throws Exception {
        UserResponse mockResponse = new UserResponse(
                "Hello Bob",
                new User(4L, "Bob Williams", "bwilliams", "bob.w@example.com",
                        "321 Elm St, Seattle, WA 98101", "555-444-5555")
        );
        when(helloService.greet("Bob")).thenReturn(mockResponse);

        mockMvc.perform(get("/hello").param("name", "Bob").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user.id").exists())
                .andExpect(jsonPath("$.user.name").exists())
                .andExpect(jsonPath("$.user.username").exists())
                .andExpect(jsonPath("$.user.email").exists())
                .andExpect(jsonPath("$.user.address").exists())
                .andExpect(jsonPath("$.user.phone").exists());
    }

    @Test
    @DisplayName("GET /hello returns JSON content type")
    void hello_returnsJsonContentType() throws Exception {
        UserResponse mockResponse = new UserResponse(
                "Hello World",
                new User(0L, "World", "world", "hello@example.com", "Unknown", "N/A")
        );
        when(helloService.greet(null)).thenReturn(mockResponse);

        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }
}
