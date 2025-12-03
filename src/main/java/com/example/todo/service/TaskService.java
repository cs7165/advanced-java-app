package com.example.todo.service;
import com.example.todo.model.Task;import org.springframework.stereotype.Service;
import java.util.*;import java.util.concurrent.*;
@Service
public class TaskService {
 private final Map<String,Task> db=new ConcurrentHashMap<>();
 public List<Task> findAll(){return new ArrayList<>(db.values());}
 public Optional<Task> findById(String id){return Optional.ofNullable(db.get(id));}
 public Task create(Task t){Task x=new Task(t.getTitle(),t.getDescription());db.put(x.getId(),x);return x;}
 public Optional<Task> update(String id,Task u){return Optional.ofNullable(db.get(id)).map(e->{ if(u.getTitle()!=null)e.setTitle(u.getTitle()); if(u.getDescription()!=null)e.setDescription(u.getDescription()); e.setCompleted(u.isCompleted()); return e;});}
 public boolean delete(String id){return db.remove(id)!=null;}
 public long count(){return db.size();}
}