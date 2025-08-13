package com.task_manager.task_manager.Service;



import com.task_manager.task_manager.DTOs.TaskRequestDTO;
import com.task_manager.task_manager.DTOs.TaskResponseDTO;
import com.task_manager.task_manager.ExceptionHandling.TaskNotFoundException;
import com.task_manager.task_manager.Repository.TaskRepository;

import com.task_manager.task_manager.models.Task;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@NoArgsConstructor
@AllArgsConstructor
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;


    // Create
    public TaskResponseDTO createTask(TaskRequestDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        Task savedTask = taskRepository.save(task);
        return mapToResponseDTO(savedTask);
    }

    // Get All
    public List<TaskResponseDTO> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // Get By ID
    public TaskResponseDTO getTaskById(String id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with ID: " + id));
        return mapToResponseDTO(task);
    }

    // Update
    public TaskResponseDTO updateTask(String id, TaskRequestDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with ID: " + id));
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        Task updatedTask = taskRepository.save(task);
        return mapToResponseDTO(updatedTask);
    }

    // Delete
    public void deleteTask(String id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException("Task not found with ID: " + id);
        }
        taskRepository.deleteById(id);
    }

    // Mapping method
    private TaskResponseDTO mapToResponseDTO(Task task) {
        TaskResponseDTO response = new TaskResponseDTO();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        return response;
    }
}
