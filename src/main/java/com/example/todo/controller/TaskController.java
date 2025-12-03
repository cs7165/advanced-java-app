package com.example.todo.controller;
import com.example.todo.model.Task;import com.example.todo.service.TaskService;
import jakarta.validation.Valid;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;
import java.time.*;import java.util.*;
@RestController @RequestMapping("/api")
public class TaskController {
 private final TaskService svc;
 public TaskController(TaskService svc){this.svc=svc;}
 @GetMapping("/health") public Map<String,Object> health(){return Map.of("status","UP","timestamp",Instant.now(),"count",svc.count());}
 @GetMapping("/tasks") public List<Task> all(){return svc.findAll();}
 @GetMapping("/tasks/{id}") public ResponseEntity<Task> one(@PathVariable String id){return svc.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PostMapping("/tasks") public ResponseEntity<Task> create(@Valid @RequestBody Task t){return ResponseEntity.ok(svc.create(t));}
 @PutMapping("/tasks/{id}") public ResponseEntity<Task> update(@PathVariable String id,@Valid @RequestBody Task t){return svc.update(id,t).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/tasks/{id}") public ResponseEntity<Void> del(@PathVariable String id){return svc.delete(id)?ResponseEntity.noContent().build():ResponseEntity.notFound().build();}
}