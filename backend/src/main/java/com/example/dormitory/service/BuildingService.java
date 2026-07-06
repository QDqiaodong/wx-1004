package com.example.dormitory.service;

import com.example.dormitory.entity.Building;

import java.util.List;

public interface BuildingService {
    
    Building createBuilding(Building building);
    
    Building updateBuilding(Long id, Building building);
    
    void deleteBuilding(Long id);
    
    Building getBuildingById(Long id);
    
    List<Building> getAllBuildings();
}