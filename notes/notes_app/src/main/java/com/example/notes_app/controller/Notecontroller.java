package com.example.notes_app.controller;
import com.example.notes_app.entity.Note;
import com.example.notes_app.entity.Priority;
import com.example.notes_app.entity.Status;
import com.example.notes_app.service.Noteservice;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin("*")
public class Notecontroller {
        private final Noteservice noteservice;
        public Notecontroller(Noteservice noteservice){
            this.noteservice = noteservice;
        }
    @PostMapping
    public Note createNote(@Valid @RequestBody Note note) {
        return noteservice.createNote(note);
    }
    @GetMapping
    public List<Note> getAllNotes() {
        return noteservice.getAllNotes();
    }
    @GetMapping("/{id}")
    public Note getNoteById(@PathVariable Long id) {
        return noteservice.getNoteById(id);
    }
    @PutMapping("/{id}")
    public Note updateNote(@PathVariable Long id,
                           @RequestBody Note note) {
        return noteservice.updateNote(id, note);
    }
    @DeleteMapping("/{id}")
    public String deleteNote(@PathVariable Long id) {
        noteservice.deleteNote(id);
        return "Note deleted successfully";
    }


    @GetMapping("/search")
    public List<Note> searchNotes(@RequestParam String keyword) {
        return noteservice.searchNotes(keyword);
    }

    @GetMapping("/category/{category}")
    public List<Note> getByCategory(@PathVariable String category) {
        return noteservice.getNotesByCategory(category);
    }

    @GetMapping("/priority/{priority}")
    public List<Note> getByPriority(@PathVariable Priority priority) {
        return noteservice.getNotesByPriority(priority);
    }

    @GetMapping("/status/{status}")
    public List<Note> getByStatus(@PathVariable Status status) {
        return noteservice.getNotesByStatus(status);
    }

    @GetMapping("/pinned")
    public List<Note> getPinnedNotes() {
        return noteservice.getPinnedNotes();
    }




}
