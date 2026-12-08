package com.example.aistudentassistant.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "notes", indexes = @Index(name = "idx_note_subject", columnList = "subject"))
public class Note {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=160)
    private String title;
    @Column(nullable=false, length=100)
    private String subject;
    @Column(nullable=false, columnDefinition="TEXT")
    private String content;
    @Column(nullable=false, updatable=false)
    private Instant createdAt = Instant.now();
    @Column(nullable=false)
    private Instant updatedAt = Instant.now();

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getSubject(){return subject;} public void setSubject(String subject){this.subject=subject;}
    public String getContent(){return content;} public void setContent(String content){this.content=content;}
    public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
    public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant updatedAt){this.updatedAt=updatedAt;}
}
