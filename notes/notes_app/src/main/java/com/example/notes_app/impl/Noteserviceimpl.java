package com.example.notes_app.impl;
import com.example.notes_app.entity.Note;
import com.example.notes_app.entity.Priority;
import com.example.notes_app.entity.Status;
import com.example.notes_app.repo.Noterepo;
import com.example.notes_app.service.Noteservice;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Noteserviceimpl implements Noteservice{
    private final Noterepo noterepo;
    public Noteserviceimpl(Noterepo noterepo){
        this.noterepo = noterepo;

    }

    @Override
    public Note createNote(Note note){
        return noterepo.save(note);

    }
    @Override
    public List<Note> getAllNotes(){
        return noterepo.findAll();
    }
    @Override
    public Note getNoteById(Long id){
        return noterepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

    }
    @Override
    public Note updateNote(Long id, Note updatedNote){
        Note existingNote = getNoteById(id);
        existingNote.setTitle(updatedNote.getTitle());
        existingNote.setContent(updatedNote.getContent());
        existingNote.setCategory(updatedNote.getCategory());
        existingNote.setPriority(updatedNote.getPriority());
        existingNote.setStatus(updatedNote.getStatus());
        existingNote.setPinned(updatedNote.isPinned());
        existingNote.setDueDate(updatedNote.getDueDate());
        existingNote.setReminderEnabled(updatedNote.getReminderEnabled());
        return noterepo.save(existingNote);
    }
    @Override
    public void deleteNote(Long id){
        noterepo.deleteById(id);
    }
    @Override
    public List<Note> searchNotes(String keyword) {
        return noterepo.findByTitleContainingIgnoreCase(keyword);
    }

    @Override
    public List<Note> getNotesByCategory(String category) {
        return noterepo.findByCategory(category);
    }

    @Override
    public List<Note> getNotesByPriority(Priority priority) {
        return noterepo.findByPriority(priority);
    }

    @Override
    public List<Note> getNotesByStatus(Status status) {
        return noterepo.findByStatus(status);
    }

    @Override
    public List<Note> getPinnedNotes() {
        return noterepo.findByPinned(true);
    }
}
