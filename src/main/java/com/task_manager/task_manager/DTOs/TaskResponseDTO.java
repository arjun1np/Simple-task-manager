package com.task_manager.task_manager.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TaskResponseDTO {
    private String id;
    private String title;
    private  String description;

}
