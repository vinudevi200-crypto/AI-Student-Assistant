package com.example.aistudentassistant.repository;
import com.example.aistudentassistant.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface NoteRepository extends JpaRepository<Note,Long>{ List<Note> findByTitleContainingIgnoreCaseOrSubjectContainingIgnoreCaseOrContentContainingIgnoreCase(String title,String subject,String content); }