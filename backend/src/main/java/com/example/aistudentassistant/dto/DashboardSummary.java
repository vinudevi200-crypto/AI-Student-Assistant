package com.example.aistudentassistant.dto;
import java.util.List;
import com.example.aistudentassistant.entity.StudyPlan;
public record DashboardSummary(long noteCount,long pendingTaskCount,long totalStudySessions,List<StudyPlan> upcomingSessions){}