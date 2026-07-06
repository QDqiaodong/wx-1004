package com.example.dormitory.controller;

import com.example.dormitory.dto.NoteDTO;
import com.example.dormitory.entity.Note;
import com.example.dormitory.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {
    
    private final NoteService noteService;
    
    @GetMapping("/locker/{lockerId}")
    public ResponseEntity<List<Note>> getNotesByLocker(@PathVariable Long lockerId) {
        return ResponseEntity.ok(noteService.getNotesByLocker(lockerId));
    }
    
    @GetMapping("/locker/{lockerId}/type/{noteType}")
    public ResponseEntity<List<Note>> getNotesByLockerAndType(
            @PathVariable Long lockerId,
            @PathVariable String noteType) {
        return ResponseEntity.ok(noteService.getNotesByLockerAndType(lockerId, noteType));
    }
    
    @PostMapping("/locker/{lockerId}")
    public ResponseEntity<Note> addNote(
            @PathVariable Long lockerId,
            @Valid @RequestBody NoteDTO dto) {
        return ResponseEntity.ok(noteService.addNote(lockerId, dto));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(
            @PathVariable Long id,
            @Valid @RequestBody NoteDTO dto) {
        return ResponseEntity.ok(noteService.updateNote(id, dto));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return ResponseEntity.ok().build();
    }
}