package com.example.dormitory.service.impl;

import com.example.dormitory.entity.Building;
import com.example.dormitory.repository.BuildingRepository;
import com.example.dormitory.service.BuildingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BuildingServiceImpl implements BuildingService {
    
    private final BuildingRepository buildingRepository;
    
    @Override
    @Transactional
    public Building createBuilding(Building building) {
        if (buildingRepository.existsByCode(building.getCode())) {
            throw new IllegalArgumentException("楼栋编码已存在");
        }
        return buildingRepository.save(building);
    }
    
    @Override
    @Transactional
    public Building updateBuilding(Long id, Building building) {
        Building existing = buildingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("楼栋不存在"));
        
        if (building.getCode() != null && !building.getCode().equals(existing.getCode())) {
            if (buildingRepository.existsByCode(building.getCode())) {
                throw new IllegalArgumentException("楼栋编码已存在");
            }
            existing.setCode(building.getCode());
        }
        
        if (building.getName() != null) {
            existing.setName(building.getName());
        }
        
        return buildingRepository.save(existing);
    }
    
    @Override
    @Transactional
    public void deleteBuilding(Long id) {
        if (!buildingRepository.existsById(id)) {
            throw new IllegalArgumentException("楼栋不存在");
        }
        buildingRepository.deleteById(id);
    }
    
    @Override
    public Building getBuildingById(Long id) {
        return buildingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("楼栋不存在"));
    }
    
    @Override
    public List<Building> getAllBuildings() {
        return buildingRepository.findAll();
    }
}