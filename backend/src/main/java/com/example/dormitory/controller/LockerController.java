package com.example.dormitory.controller;

import com.example.dormitory.dto.DormitoryChangeDTO;
import com.example.dormitory.dto.LockerCreateDTO;
import com.example.dormitory.dto.LockerDetailDTO;
import com.example.dormitory.dto.LockerUpdateDTO;
import com.example.dormitory.entity.Locker;
import com.example.dormitory.service.LockerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/lockers")
@RequiredArgsConstructor
public class LockerController {
    
    private final LockerService lockerService;
    
    @GetMapping
    public ResponseEntity<List<Locker>> getAllLockers() {
        return ResponseEntity.ok(lockerService.getAllLockers());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<LockerDetailDTO> getLockerDetail(@PathVariable Long id) {
        return ResponseEntity.ok(lockerService.getLockerDetail(id));
    }
    
    @GetMapping("/building/{buildingId}")
    public ResponseEntity<List<Locker>> getLockersByBuilding(@PathVariable Long buildingId) {
        return ResponseEntity.ok(lockerService.getLockersByBuilding(buildingId));
    }
    
    @GetMapping("/dormitory/{dormitoryId}")
    public ResponseEntity<List<Locker>> getLockersByDormitory(@PathVariable Long dormitoryId) {
        return ResponseEntity.ok(lockerService.getLockersByDormitory(dormitoryId));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Locker>> searchLockersByNoteType(
            @RequestParam String noteType,
            @RequestParam(required = false) Long buildingId) {
        if (buildingId != null) {
            return ResponseEntity.ok(lockerService.searchLockersByNoteTypeAndBuilding(noteType, buildingId));
        }
        return ResponseEntity.ok(lockerService.searchLockersByNoteType(noteType));
    }
    
    @PostMapping
    public ResponseEntity<Locker> createLocker(@Valid @RequestBody LockerCreateDTO dto) {
        return ResponseEntity.ok(lockerService.createLocker(dto));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Locker> updateLocker(@PathVariable Long id, @RequestBody LockerUpdateDTO dto) {
        return ResponseEntity.ok(lockerService.updateLocker(id, dto));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocker(@PathVariable Long id) {
        lockerService.deleteLocker(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/change-dormitory")
    public ResponseEntity<Map<String, String>> changeDormitory(
            @PathVariable Long id,
            @Valid @RequestBody DormitoryChangeDTO dto) {
        lockerService.changeDormitory(id, dto);
        return ResponseEntity.ok(Map.of("message", "宿舍调整成功"));
    }
}