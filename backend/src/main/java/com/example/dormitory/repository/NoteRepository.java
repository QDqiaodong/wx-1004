package com.example.dormitory.repository;

import com.example.dormitory.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    
    List<Note> findByLockerId(Long lockerId);
    
    List<Note> findByLockerIdAndNoteType(Long lockerId, String noteType);
    
    @Query("SELECT DISTINCT l FROM Locker l JOIN Note n ON l.id = n.lockerId WHERE n.noteType = :noteType")
    List<com.example.dormitory.entity.Locker> findLockersByNoteType(@Param("noteType") String noteType);
    
    @Query("SELECT DISTINCT l FROM Locker l JOIN Note n ON l.id = n.lockerId WHERE n.noteType = :noteType AND l.buildingId = :buildingId")
    List<com.example.dormitory.entity.Locker> findLockersByNoteTypeAndBuildingId(@Param("noteType") String noteType, @Param("buildingId") Long buildingId);
    
    void deleteByLockerId(Long lockerId);
}