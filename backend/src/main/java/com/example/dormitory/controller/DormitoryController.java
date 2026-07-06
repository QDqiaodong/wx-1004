package com.example.dormitory.controller;

import com.example.dormitory.entity.Dormitory;
import com.example.dormitory.service.DormitoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dormitories")
@RequiredArgsConstructor
public class DormitoryController {
    
    private final DormitoryService dormitoryService;
    
    @GetMapping
    public ResponseEntity<List<Dormitory>> getAllDormitories() {
        return ResponseEntity.ok(dormitoryService.getAllDormitories());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Dormitory> getDormitoryById(@PathVariable Long id) {
        return ResponseEntity.ok(dormitoryService.getDormitoryById(id));
    }
    
    @GetMapping("/building/{buildingId}")
    public ResponseEntity<List<Dormitory>> getDormitoriesByBuilding(@PathVariable Long buildingId) {
        return ResponseEntity.ok(dormitoryService.getDormitoriesByBuilding(buildingId));
    }
    
    @PostMapping
    public ResponseEntity<Dormitory> createDormitory(@RequestBody Dormitory dormitory) {
        return ResponseEntity.ok(dormitoryService.createDormitory(dormitory));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Dormitory> updateDormitory(@PathVariable Long id, @RequestBody Dormitory dormitory) {
        return ResponseEntity.ok(dormitoryService.updateDormitory(id, dormitory));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDormitory(@PathVariable Long id) {
        dormitoryService.deleteDormitory(id);
        return ResponseEntity.ok().build();
    }
}