package com.example.aistudentassistant.controller;
import com.example.aistudentassistant.dto.TaskRequest;
import com.example.aistudentassistant.entity.Task;
import com.example.aistudentassistant.exception.ResourceNotFoundException;
import com.example.aistudentassistant.repository.TaskRepository;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;
@RestController @RequestMapping("/api/tasks")
public class TaskController { private final TaskRepository repo; public TaskController(TaskRepository repo){this.repo=repo;}
 @GetMapping public List<Task> all(){return repo.findAll();}
 @GetMapping("/{id}") public Task one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Task not found"));}
 @PostMapping public ResponseEntity<Task> create(@Valid @RequestBody TaskRequest r){Task t=new Task();apply(t,r);return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(t));}
 @PutMapping("/{id}") public Task update(@PathVariable Long id,@Valid @RequestBody TaskRequest r){Task t=one(id);apply(t,r);t.setUpdatedAt(Instant.now());return repo.save(t);}
 @PatchMapping("/{id}/completion") public Task completion(@PathVariable Long id,@RequestBody Map<String,Boolean> body){Task t=one(id);if(!body.containsKey("completed"))throw new IllegalArgumentException("completed is required");t.setCompleted(body.get("completed"));t.setUpdatedAt(Instant.now());return repo.save(t);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){one(id);repo.deleteById(id);return ResponseEntity.noContent().build();}
 private void apply(Task t,TaskRequest r){t.setTitle(r.title().trim());t.setDescription(r.description());t.setDueDate(r.dueDate());t.setPriority(r.priority()==null?"MEDIUM":r.priority());t.setCompleted(r.completed());}
}