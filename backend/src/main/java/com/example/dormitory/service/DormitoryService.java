package com.example.dormitory.service;

import com.example.dormitory.entity.Dormitory;

import java.util.List;

public interface DormitoryService {
    
    Dormitory createDormitory(Dormitory dormitory);
    
    Dormitory updateDormitory(Long id, Dormitory dormitory);
    
    void deleteDormitory(Long id);
    
    Dormitory getDormitoryById(Long id);
    
    List<Dormitory> getAllDormitories();
    
    List<Dormitory> getDormitoriesByBuilding(Long buildingId);
}