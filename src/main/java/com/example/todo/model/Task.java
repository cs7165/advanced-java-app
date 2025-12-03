package com.example.todo.model;
import jakarta.validation.constraints.*;import java.time.*;import java.util.*;
public class Task {
 private String id; @NotBlank @Size(min=3,max=100) private String title;
 @Size(max=255) private String description; private boolean completed;
 private LocalDateTime createdAt; private LocalDateTime updatedAt;
 public Task(){id=UUID.randomUUID().toString();createdAt=updatedAt=LocalDateTime.now();}
 public Task(String t,String d){this();title=t;description=d;}
 public String getId(){return id;} public String getTitle(){return title;}
 public void setTitle(String t){title=t;updatedAt=LocalDateTime.now();}
 public String getDescription(){return description;}
 public void setDescription(String d){description=d;updatedAt=LocalDateTime.now();}
 public boolean isCompleted(){return completed;}
 public void setCompleted(boolean c){completed=c;updatedAt=LocalDateTime.now();}
 public LocalDateTime getCreatedAt(){return createdAt;}
 public LocalDateTime getUpdatedAt(){return updatedAt;}
}