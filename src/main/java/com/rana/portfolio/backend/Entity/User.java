package com.rana.portfolio.backend.Entity;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document("users")
public class User {
    @Id
    private String id;
    private String email;          // must be exactly 'email'
    private String passwordHash;
    private List<String> roles;
    // getters/setters or Lombok
}
