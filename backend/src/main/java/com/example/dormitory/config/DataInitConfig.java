package com.example.dormitory.config;

import com.example.dormitory.entity.Building;
import com.example.dormitory.entity.Dormitory;
import com.example.dormitory.repository.BuildingRepository;
import com.example.dormitory.repository.DormitoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.Arrays;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitConfig {
    
    private final RedisTemplate<String, Object> redisTemplate;
    
    @Bean
    public CommandLineRunner initData(BuildingRepository buildingRepository, DormitoryRepository dormitoryRepository) {
        return args -> {
            if (buildingRepository.count() == 0) {
                Building building1 = new Building();
                building1.setName("1号楼");
                building1.setCode("B001");
                buildingRepository.save(building1);
                
                Building building2 = new Building();
                building2.setName("2号楼");
                building2.setCode("B002");
                buildingRepository.save(building2);
                
                Building building3 = new Building();
                building3.setName("3号楼");
                building3.setCode("B003");
                buildingRepository.save(building3);
                
                List<Building> buildings = buildingRepository.findAll();
                
                for (Building building : buildings) {
                    for (int floor = 1; floor <= 6; floor++) {
                        for (int room = 101; room <= 104; room++) {
                            Dormitory dormitory = new Dormitory();
                            dormitory.setBuildingId(building.getId());
                            dormitory.setRoomNumber(floor + "-" + room);
                            dormitory.setFloor(floor);
                            dormitoryRepository.save(dormitory);
                        }
                    }
                }
            }
            
            redisTemplate.delete("locker_sizes");
            List<String> sizes = Arrays.asList("小型(30x40x50cm)", "中型(40x50x60cm)", "大型(50x60x80cm)", "特大(60x80x100cm)");
            redisTemplate.opsForList().rightPushAll("locker_sizes", sizes.toArray());
        };
    }
}