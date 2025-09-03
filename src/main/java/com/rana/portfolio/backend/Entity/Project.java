package com.rana.portfolio.backend.Entity;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("projects")
public class Project {
    @Id
    private String id;
    private String title;
    private String description;
    private java.util.List<String> tech;
    private Integer year;
    private Boolean featured;
    private String codeUrl;
    private String liveUrl;
    private String imageUrl;
    private java.time.Instant createdAt;
    private java.time.Instant updatedAt;
}
