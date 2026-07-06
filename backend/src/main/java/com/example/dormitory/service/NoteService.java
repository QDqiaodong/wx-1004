package com.example.dormitory.service;

import com.example.dormitory.dto.NoteDTO;
import com.example.dormitory.entity.Note;

import java.util.List;

public interface NoteService {
    
    Note addNote(Long lockerId, NoteDTO dto);
    
    Note updateNote(Long id, NoteDTO dto);
    
    void deleteNote(Long id);
    
    List<Note> getNotesByLocker(Long lockerId);
    
    List<Note> getNotesByLockerAndType(Long lockerId, String noteType);
}