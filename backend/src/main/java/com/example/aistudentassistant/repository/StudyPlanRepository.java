package com.example.aistudentassistant.repository;
import com.example.aistudentassistant.entity.StudyPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface StudyPlanRepository extends JpaRepository<StudyPlan,Long>{ List<StudyPlan> findByStudyDateGreaterThanEqualOrderByStudyDateAscStartTimeAsc(LocalDate date); }