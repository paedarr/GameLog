package com.yourname.gamelog;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

// logic here is incorrect, adjust
// opening bug to track this mongo DB issue on git

@Document(collection = "users")
public class User {

    @Id
    private String id;
    private String username;
    private String email;
    private Instant createdAt = Instant.now();

    public User() {}

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Instant getCreatedAt() { return createdAt; }
}