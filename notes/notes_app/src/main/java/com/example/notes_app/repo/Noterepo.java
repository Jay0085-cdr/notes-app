package com.example.notes_app.repo;
import com.example.notes_app.entity.Note;
import com.example.notes_app.entity.Priority;
import com.example.notes_app.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Noterepo extends JpaRepository<Note, Long>{
    List<Note> findByCategory(String category);

    List<Note> findByPriority(Priority priority);

    List<Note> findByStatus(Status status);

    List<Note> findByPinned(boolean pinned);

    List<Note> findByTitleContainingIgnoreCase(String keyword);
}
