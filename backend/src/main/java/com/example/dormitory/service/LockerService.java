package com.example.dormitory.service;

import com.example.dormitory.dto.DormitoryChangeDTO;
import com.example.dormitory.dto.LockerCreateDTO;
import com.example.dormitory.dto.LockerDetailDTO;
import com.example.dormitory.dto.LockerUpdateDTO;
import com.example.dormitory.entity.Locker;

import java.util.List;

public interface LockerService {
    
    Locker createLocker(LockerCreateDTO dto);
    
    Locker updateLocker(Long id, LockerUpdateDTO dto);
    
    void deleteLocker(Long id);
    
    LockerDetailDTO getLockerDetail(Long id);
    
    List<Locker> getAllLockers();
    
    List<Locker> getLockersByBuilding(Long buildingId);
    
    List<Locker> getLockersByDormitory(Long dormitoryId);
    
    void changeDormitory(Long lockerId, DormitoryChangeDTO dto);
    
    List<Locker> searchLockersByNoteType(String noteType);
    
    List<Locker> searchLockersByNoteTypeAndBuilding(String noteType, Long buildingId);
}