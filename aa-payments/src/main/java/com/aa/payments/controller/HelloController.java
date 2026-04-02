package com.aa.payments.controller;

import com.aa.payments.model.UserResponse;
import com.aa.payments.service.HelloService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    /**
     * GET /hello
     * Optional query param: name
     * Without name  → { message: "Hello World", user: {...} }
     * With ?name=Joe → { message: "Hello Joe",   user: {...} }
     */
    @GetMapping("/hello")
    public ResponseEntity<UserResponse> hello(
            @RequestParam(value = "name", required = false) String name) {
        UserResponse response = helloService.greet(name);
        return ResponseEntity.ok(response);
    }
}
