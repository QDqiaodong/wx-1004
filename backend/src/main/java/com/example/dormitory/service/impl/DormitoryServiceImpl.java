package com.example.dormitory.service.impl;

import com.example.dormitory.entity.Dormitory;
import com.example.dormitory.repository.DormitoryRepository;
import com.example.dormitory.service.DormitoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DormitoryServiceImpl implements DormitoryService {
    
    private final DormitoryRepository dormitoryRepository;
    
    @Override
    @Transactional
    public Dormitory createDormitory(Dormitory dormitory) {
        return dormitoryRepository.save(dormitory);
    }
    
    @Override
    @Transactional
    public Dormitory updateDormitory(Long id, Dormitory dormitory) {
        Dormitory existing = dormitoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("宿舍不存在"));
        
        if (dormitory.getRoomNumber() != null) {
            existing.setRoomNumber(dormitory.getRoomNumber());
        }
        if (dormitory.getFloor() != null) {
            existing.setFloor(dormitory.getFloor());
        }
        if (dormitory.getBuildingId() != null) {
            existing.setBuildingId(dormitory.getBuildingId());
        }
        
        return dormitoryRepository.save(existing);
    }
    
    @Override
    @Transactional
    public void deleteDormitory(Long id) {
        if (!dormitoryRepository.existsById(id)) {
            throw new IllegalArgumentException("宿舍不存在");
        }
        dormitoryRepository.deleteById(id);
    }
    
    @Override
    public Dormitory getDormitoryById(Long id) {
        return dormitoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("宿舍不存在"));
    }
    
    @Override
    public List<Dormitory> getAllDormitories() {
        return dormitoryRepository.findAll();
    }
    
    @Override
    public List<Dormitory> getDormitoriesByBuilding(Long buildingId) {
        return dormitoryRepository.findByBuildingId(buildingId);
    }
}