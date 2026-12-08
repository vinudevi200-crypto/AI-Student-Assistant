package com.example.aistudentassistant.controller;
import com.example.aistudentassistant.dto.NoteRequest;
import com.example.aistudentassistant.entity.Note;
import com.example.aistudentassistant.exception.ResourceNotFoundException;
import com.example.aistudentassistant.repository.NoteRepository;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;
@RestController @RequestMapping("/api/notes")
public class NoteController { private final NoteRepository repo; public NoteController(NoteRepository repo){this.repo=repo;}
 @GetMapping public List<Note> all(@RequestParam(required=false) String search){return search==null||search.isBlank()?repo.findAll():repo.findByTitleContainingIgnoreCaseOrSubjectContainingIgnoreCaseOrContentContainingIgnoreCase(search,search,search);}
 @GetMapping("/{id}") public Note one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Note not found"));}
 @PostMapping public ResponseEntity<Note> create(@Valid @RequestBody NoteRequest r){Note n=new Note();n.setTitle(r.title().trim());n.setSubject(r.subject().trim());n.setContent(r.content().trim());return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(n));}
 @PutMapping("/{id}") public Note update(@PathVariable Long id,@Valid @RequestBody NoteRequest r){Note n=one(id);n.setTitle(r.title().trim());n.setSubject(r.subject().trim());n.setContent(r.content().trim());n.setUpdatedAt(Instant.now());return repo.save(n);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){one(id);repo.deleteById(id);return ResponseEntity.noContent().build();}
}