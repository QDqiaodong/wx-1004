package com.example.dormitory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LockerCreateDTO {
    
    @NotBlank(message = "柜体编号不能为空")
    private String code;
    
    @NotBlank(message = "容量规格不能为空")
    private String capacity;
    
    @NotNull(message = "楼栋ID不能为空")
    private Long buildingId;
    
    private Long dormitoryId;
}