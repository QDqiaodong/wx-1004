package com.example.dormitory.dto;

import lombok.Data;

@Data
public class LockerUpdateDTO {
    
    private String code;
    
    private String capacity;
    
    private Long buildingId;
    
    private Long dormitoryId;
    
    private String status;
}