package com.example.aistudentassistant.controller;
import com.example.aistudentassistant.dto.StudyPlanRequest;
import com.example.aistudentassistant.entity.StudyPlan;
import com.example.aistudentassistant.exception.ResourceNotFoundException;
import com.example.aistudentassistant.repository.StudyPlanRepository;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.*;
import java.util.*;
@RestController @RequestMapping("/api/study-plans")
public class StudyPlanController { private final StudyPlanRepository repo; public StudyPlanController(StudyPlanRepository repo){this.repo=repo;}
 @GetMapping public List<StudyPlan> all(@RequestParam(required=false) LocalDate date){return date==null?repo.findAll():repo.findByStudyDateGreaterThanEqualOrderByStudyDateAscStartTimeAsc(date);}
 @GetMapping("/{id}") public StudyPlan one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Study plan not found"));}
 @PostMapping public ResponseEntity<StudyPlan> create(@Valid @RequestBody StudyPlanRequest r){validate(r,null);StudyPlan p=new StudyPlan();apply(p,r);return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));}
 @PutMapping("/{id}") public StudyPlan update(@PathVariable Long id,@Valid @RequestBody StudyPlanRequest r){StudyPlan p=one(id);validate(r,id);apply(p,r);p.setUpdatedAt(Instant.now());return repo.save(p);}
 @PatchMapping("/{id}/completion") public StudyPlan completion(@PathVariable Long id,@RequestBody Map<String,Boolean> body){StudyPlan p=one(id);p.setStatus(Boolean.TRUE.equals(body.get("completed"))?"COMPLETED":"PLANNED");p.setUpdatedAt(Instant.now());return repo.save(p);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){one(id);repo.deleteById(id);return ResponseEntity.noContent().build();}
 private void apply(StudyPlan p,StudyPlanRequest r){p.setTitle(r.title().trim());p.setSubject(r.subject().trim());p.setStudyDate(r.studyDate());p.setStartTime(r.startTime());p.setEndTime(r.endTime());p.setStatus(r.status()==null?"PLANNED":r.status());p.setDescription(r.description());}
 private void validate(StudyPlanRequest r,Long id){if(!r.endTime().isAfter(r.startTime()))throw new IllegalArgumentException("End time must be after start time");for(StudyPlan p:repo.findAll()){if(id!=null&&p.getId().equals(id))continue;if(p.getStudyDate().equals(r.studyDate())&&r.startTime().isBefore(p.getEndTime())&&r.endTime().isAfter(p.getStartTime()))throw new IllegalArgumentException("This session overlaps an existing study plan");}}
}