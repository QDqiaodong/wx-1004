package com.example.dormitory.repository;

import com.example.dormitory.entity.Locker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LockerRepository extends JpaRepository<Locker, Long> {
    
    Optional<Locker> findByCode(String code);
    
    boolean existsByCode(String code);
    
    List<Locker> findByBuildingId(Long buildingId);
    
    List<Locker> findByDormitoryId(Long dormitoryId);
    
    List<Locker> findByStatus(String status);
    
    @Query("SELECT l FROM Locker l WHERE l.buildingId = :buildingId AND (:dormitoryId IS NULL OR l.dormitoryId = :dormitoryId)")
    List<Locker> findByBuildingIdAndDormitoryId(@Param("buildingId") Long buildingId, @Param("dormitoryId") Long dormitoryId);
}