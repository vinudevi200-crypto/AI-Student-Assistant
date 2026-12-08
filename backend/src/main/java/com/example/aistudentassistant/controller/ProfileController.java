package com.example.aistudentassistant.controller;
import com.example.aistudentassistant.dto.ProfileRequest;
import com.example.aistudentassistant.entity.StudentProfile;
import com.example.aistudentassistant.repository.ProfileRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
@RestController @RequestMapping("/api/profile")
public class ProfileController {private final ProfileRepository repo;public ProfileController(ProfileRepository repo){this.repo=repo;}
 @GetMapping public StudentProfile get(){return repo.findAll().stream().findFirst().orElseGet(()->repo.save(new StudentProfile()));}
 @PutMapping public StudentProfile update(@Valid @RequestBody ProfileRequest r){StudentProfile p=get();p.setName(r.name().trim());p.setEmail(r.email());p.setCourse(r.course());p.setYearOfStudy(r.yearOfStudy());p.setUpdatedAt(Instant.now());return repo.save(p);}
}