package com.aa.payments.service;

import com.aa.payments.model.User;
import com.aa.payments.model.UserResponse;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class HelloService {

    // Simulated user data store keyed by first name (case-insensitive)
    private static final Map<String, User> USER_DATA = new HashMap<>();

    static {
        USER_DATA.put("joe", new User(1L, "Joe Smith", "jsmith", "joe.smith@example.com", "123 Main St, Springfield, IL 62701", "555-123-4567"));
        USER_DATA.put("jane", new User(2L, "Jane Doe", "jdoe", "jane.doe@example.com", "456 Oak Ave, Chicago, IL 60601", "555-987-6543"));
        USER_DATA.put("alice", new User(3L, "Alice Johnson", "ajohnson", "alice.j@example.com", "789 Pine Rd, Austin, TX 73301", "555-222-3333"));
        USER_DATA.put("bob", new User(4L, "Bob Williams", "bwilliams", "bob.w@example.com", "321 Elm St, Seattle, WA 98101", "555-444-5555"));
    }

    public UserResponse greet(String name) {
        if (name == null || name.isBlank()) {
            // No name provided — return generic hello
            User anonymous = new User(0L, "World", "world", "hello@example.com", "Unknown", "N/A");
            return new UserResponse("Hello World", anonymous);
        }

        User user = USER_DATA.get(name.trim().toLowerCase());
        if (user == null) {
            // Name provided but not in our store — create a placeholder user
            user = new User(
                    (long) (Math.abs(name.hashCode()) % 10000),
                    name.trim(),
                    name.trim().toLowerCase().replaceAll("\\s+", "."),
                    name.trim().toLowerCase().replaceAll("\\s+", ".") + "@example.com",
                    "Address not on file",
                    "Phone not on file"
            );
        }

        String message = "Hello " + user.getName().split(" ")[0];
        return new UserResponse(message, user);
    }
}
