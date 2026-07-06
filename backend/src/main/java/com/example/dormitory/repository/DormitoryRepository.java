package com.example.dormitory.repository;

import com.example.dormitory.entity.Dormitory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DormitoryRepository extends JpaRepository<Dormitory, Long> {
    
    List<Dormitory> findByBuildingId(Long buildingId);
    
    List<Dormitory> findByBuildingIdAndFloor(Long buildingId, Integer floor);
}