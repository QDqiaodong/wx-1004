package com.example.dormitory.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class LockerDetailDTO {
    
    private Long id;
    
    private String code;
    
    private String capacity;
    
    private Long buildingId;
    
    private String buildingName;
    
    private Long dormitoryId;
    
    private String dormitoryRoomNumber;
    
    private String status;
    
    private LocalDateTime createdAt;
    
    private List<NoteDTO> notes;
}