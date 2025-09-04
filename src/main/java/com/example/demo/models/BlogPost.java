package com.example.demo.models;


import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "blogposts")
public class BlogPost {
  
    LocalDateTime created;
    LocalDateTime lastModified;
    
    String content;
}
