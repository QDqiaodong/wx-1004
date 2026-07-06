package com.example.dormitory.service.impl;

import com.example.dormitory.dto.DormitoryChangeDTO;
import com.example.dormitory.dto.LockerCreateDTO;
import com.example.dormitory.dto.LockerDetailDTO;
import com.example.dormitory.dto.LockerUpdateDTO;
import com.example.dormitory.dto.NoteDTO;
import com.example.dormitory.entity.Building;
import com.example.dormitory.entity.Dormitory;
import com.example.dormitory.entity.Locker;
import com.example.dormitory.entity.LockerChangeRecord;
import com.example.dormitory.entity.Note;
import com.example.dormitory.repository.BuildingRepository;
import com.example.dormitory.repository.DormitoryRepository;
import com.example.dormitory.repository.LockerChangeRecordRepository;
import com.example.dormitory.repository.LockerRepository;
import com.example.dormitory.repository.NoteRepository;
import com.example.dormitory.service.LockerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LockerServiceImpl implements LockerService {
    
    private final LockerRepository lockerRepository;
    private final NoteRepository noteRepository;
    private final BuildingRepository buildingRepository;
    private final DormitoryRepository dormitoryRepository;
    private final LockerChangeRecordRepository changeRecordRepository;
    
    @Override
    @Transactional
    public Locker createLocker(LockerCreateDTO dto) {
        if (lockerRepository.existsByCode(dto.getCode())) {
            throw new IllegalArgumentException("柜体编号已存在");
        }
        
        Locker locker = new Locker();
        locker.setCode(dto.getCode());
        locker.setCapacity(dto.getCapacity());
        locker.setBuildingId(dto.getBuildingId());
        locker.setDormitoryId(dto.getDormitoryId());
        
        return lockerRepository.save(locker);
    }
    
    @Override
    @Transactional
    public Locker updateLocker(Long id, LockerUpdateDTO dto) {
        Locker locker = lockerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("储物柜不存在"));
        
        if (dto.getCode() != null && !dto.getCode().equals(locker.getCode())) {
            if (lockerRepository.existsByCode(dto.getCode())) {
                throw new IllegalArgumentException("柜体编号已存在");
            }
            locker.setCode(dto.getCode());
        }
        
        if (dto.getCapacity() != null) {
            locker.setCapacity(dto.getCapacity());
        }
        if (dto.getBuildingId() != null) {
            locker.setBuildingId(dto.getBuildingId());
        }
        if (dto.getDormitoryId() != null) {
            locker.setDormitoryId(dto.getDormitoryId());
        }
        if (dto.getStatus() != null) {
            locker.setStatus(dto.getStatus());
        }
        
        return lockerRepository.save(locker);
    }
    
    @Override
    @Transactional
    public void deleteLocker(Long id) {
        if (!lockerRepository.existsById(id)) {
            throw new IllegalArgumentException("储物柜不存在");
        }
        noteRepository.deleteByLockerId(id);
        lockerRepository.deleteById(id);
    }
    
    @Override
    public LockerDetailDTO getLockerDetail(Long id) {
        Locker locker = lockerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("储物柜不存在"));
        
        List<Note> notes = noteRepository.findByLockerId(id);
        List<NoteDTO> noteDTOs = notes.stream()
                .map(n -> {
                    NoteDTO dto = new NoteDTO();
                    dto.setNoteType(n.getNoteType());
                    dto.setContent(n.getContent());
                    return dto;
                })
                .collect(Collectors.toList());
        
        Building building = buildingRepository.findById(locker.getBuildingId()).orElse(null);
        Dormitory dormitory = locker.getDormitoryId() != null ? 
                dormitoryRepository.findById(locker.getDormitoryId()).orElse(null) : null;
        
        LockerDetailDTO detail = new LockerDetailDTO();
        detail.setId(locker.getId());
        detail.setCode(locker.getCode());
        detail.setCapacity(locker.getCapacity());
        detail.setBuildingId(locker.getBuildingId());
        detail.setBuildingName(building != null ? building.getName() : null);
        detail.setDormitoryId(locker.getDormitoryId());
        detail.setDormitoryRoomNumber(dormitory != null ? dormitory.getRoomNumber() : null);
        detail.setStatus(locker.getStatus());
        detail.setCreatedAt(locker.getCreatedAt());
        detail.setNotes(noteDTOs);
        
        return detail;
    }
    
    @Override
    public List<Locker> getAllLockers() {
        return lockerRepository.findAll();
    }
    
    @Override
    public List<Locker> getLockersByBuilding(Long buildingId) {
        return lockerRepository.findByBuildingId(buildingId);
    }
    
    @Override
    public List<Locker> getLockersByDormitory(Long dormitoryId) {
        return lockerRepository.findByDormitoryId(dormitoryId);
    }
    
    @Override
    @Transactional
    public void changeDormitory(Long lockerId, DormitoryChangeDTO dto) {
        Locker locker = lockerRepository.findById(lockerId)
                .orElseThrow(() -> new IllegalArgumentException("储物柜不存在"));
        
        Long oldDormitoryId = locker.getDormitoryId();
        Long newDormitoryId = dto.getNewDormitoryId();
        
        if (oldDormitoryId != null && oldDormitoryId.equals(newDormitoryId)) {
            throw new IllegalArgumentException("新宿舍与当前宿舍相同");
        }
        
        LockerChangeRecord record = new LockerChangeRecord();
        record.setLockerId(lockerId);
        record.setOldDormitoryId(oldDormitoryId);
        record.setNewDormitoryId(newDormitoryId);
        record.setChangeReason(dto.getChangeReason());
        record.setOperator(dto.getOperator());
        
        changeRecordRepository.save(record);
        
        locker.setDormitoryId(newDormitoryId);
        lockerRepository.save(locker);
    }
    
    @Override
    public List<Locker> searchLockersByNoteType(String noteType) {
        return noteRepository.findLockersByNoteType(noteType);
    }
    
    @Override
    public List<Locker> searchLockersByNoteTypeAndBuilding(String noteType, Long buildingId) {
        return noteRepository.findLockersByNoteTypeAndBuildingId(noteType, buildingId);
    }
}