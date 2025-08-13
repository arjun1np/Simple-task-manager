package com.task_manager.task_manager.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TaskRequestDTO {
    @NotBlank(message = "Title is required")
    private String title;
    private String description;

}
