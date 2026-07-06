package com.example.dormitory.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "locker_change_record")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LockerChangeRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "locker_id", nullable = false)
    private Long lockerId;
    
    @Column(name = "old_dormitory_id")
    private Long oldDormitoryId;
    
    @Column(name = "new_dormitory_id")
    private Long newDormitoryId;
    
    @Column(name = "change_reason", length = 500)
    private String changeReason;
    
    @Column(name = "operator", nullable = false, length = 100)
    private String operator;
    
    @Column(name = "changed_at")
    private LocalDateTime changedAt;
    
    @PrePersist
    protected void onCreate() {
        changedAt = LocalDateTime.now();
    }
}