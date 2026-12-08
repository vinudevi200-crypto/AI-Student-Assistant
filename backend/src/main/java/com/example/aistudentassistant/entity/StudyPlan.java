package com.example.aistudentassistant.entity;

import jakarta.persistence.*;
import java.time.*;

@Entity
@Table(name="study_plans", indexes=@Index(name="idx_plan_date", columnList="studyDate"))
public class StudyPlan {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=160)
    private String title;
    @Column(nullable=false, length=100)
    private String subject;
    @Column(nullable=false)
    private LocalDate studyDate;
    @Column(nullable=false)
    private LocalTime startTime;
    @Column(nullable=false)
    private LocalTime endTime;
    @Column(nullable=false, length=20)
    private String status="PLANNED";
    @Column(columnDefinition="TEXT")
    private String description;
    @Column(nullable=false, updatable=false)
    private Instant createdAt=Instant.now();
    @Column(nullable=false)
    private Instant updatedAt=Instant.now();

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getSubject(){return subject;} public void setSubject(String subject){this.subject=subject;}
    public LocalDate getStudyDate(){return studyDate;} public void setStudyDate(LocalDate studyDate){this.studyDate=studyDate;}
    public LocalTime getStartTime(){return startTime;} public void setStartTime(LocalTime startTime){this.startTime=startTime;}
    public LocalTime getEndTime(){return endTime;} public void setEndTime(LocalTime endTime){this.endTime=endTime;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
    public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant updatedAt){this.updatedAt=updatedAt;}
}
