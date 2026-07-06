package com.example.dormitory.repository;

import com.example.dormitory.entity.LockerChangeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LockerChangeRecordRepository extends JpaRepository<LockerChangeRecord, Long> {
    
    List<LockerChangeRecord> findByLockerIdOrderByChangedAtDesc(Long lockerId);
    
    List<LockerChangeRecord> findByNewDormitoryId(Long dormitoryId);
}