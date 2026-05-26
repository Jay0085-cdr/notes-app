package com.example.notes_app.service;
import com.example.notes_app.entity.Note;
import com.example.notes_app.entity.Priority;
import com.example.notes_app.entity.Status;

import java.util.List;
public interface Noteservice {
    Note createNote(Note note);

    List<Note> getAllNotes();

    Note getNoteById(Long id);

    Note updateNote(Long id, Note note);

    void deleteNote(Long id);

    List<Note> searchNotes(String keyword);

    List<Note> getNotesByCategory(String category);

    List<Note> getNotesByPriority(Priority priority);

    List<Note> getNotesByStatus(Status status);

    List<Note> getPinnedNotes();
}
