package com.example.aistudentassistant.controller;
import com.example.aistudentassistant.dto.DashboardSummary;
import com.example.aistudentassistant.repository.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
@RestController @RequestMapping("/api/dashboard")
public class DashboardController {private final NoteRepository notes;private final TaskRepository tasks;private final StudyPlanRepository plans;public DashboardController(NoteRepository n,TaskRepository t,StudyPlanRepository p){notes=n;tasks=t;plans=p;}
 @GetMapping("/summary") public DashboardSummary summary(){return new DashboardSummary(notes.count(),tasks.countByCompletedFalse(),plans.count(),plans.findByStudyDateGreaterThanEqualOrderByStudyDateAscStartTimeAsc(LocalDate.now()));}
}