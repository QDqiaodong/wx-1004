package com.example.dormitory.service.impl;

import com.example.dormitory.dto.NoteDTO;
import com.example.dormitory.entity.Locker;
import com.example.dormitory.entity.Note;
import com.example.dormitory.repository.LockerRepository;
import com.example.dormitory.repository.NoteRepository;
import com.example.dormitory.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {
    
    private final NoteRepository noteRepository;
    private final LockerRepository lockerRepository;
    
    @Override
    @Transactional
    public Note addNote(Long lockerId, NoteDTO dto) {
        Locker locker = lockerRepository.findById(lockerId)
                .orElseThrow(() -> new IllegalArgumentException("储物柜不存在"));
        
        Note note = new Note();
        note.setLockerId(lockerId);
        note.setNoteType(dto.getNoteType());
        note.setContent(dto.getContent());
        
        return noteRepository.save(note);
    }
    
    @Override
    @Transactional
    public Note updateNote(Long id, NoteDTO dto) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("备注不存在"));
        
        if (dto.getNoteType() != null) {
            note.setNoteType(dto.getNoteType());
        }
        if (dto.getContent() != null) {
            note.setContent(dto.getContent());
        }
        
        return noteRepository.save(note);
    }
    
    @Override
    @Transactional
    public void deleteNote(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new IllegalArgumentException("备注不存在");
        }
        noteRepository.deleteById(id);
    }
    
    @Override
    public List<Note> getNotesByLocker(Long lockerId) {
        return noteRepository.findByLockerId(lockerId);
    }
    
    @Override
    public List<Note> getNotesByLockerAndType(Long lockerId, String noteType) {
        return noteRepository.findByLockerIdAndNoteType(lockerId, noteType);
    }
}