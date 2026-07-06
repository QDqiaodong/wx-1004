package com.example.dormitory.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DormitoryChangeDTO {
    
    @NotNull(message = "新宿舍ID不能为空")
    private Long newDormitoryId;
    
    private String changeReason;
    
    @NotNull(message = "操作人不能为空")
    private String operator;
}