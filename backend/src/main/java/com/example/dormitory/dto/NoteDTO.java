package com.example.dormitory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NoteDTO {
    
    @NotNull(message = "备注类型不能为空")
    private String noteType;
    
    @NotBlank(message = "备注内容不能为空")
    private String content;
}