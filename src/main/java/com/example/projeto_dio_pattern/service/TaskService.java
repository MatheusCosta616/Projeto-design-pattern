package com.example.projeto_dio_pattern.service;

import com.example.projeto_dio_pattern.dto.TaskDTO;
import com.example.projeto_dio_pattern.model.TaskModel;

import java.util.List;
import java.util.Optional;

public interface TaskService {
    TaskModel createTask(TaskDTO taskDTO);
    List<TaskDTO> getAllTasks();
    Optional<TaskDTO> taskById(Long id);
    TaskModel updateTask(Long id, TaskDTO taskDTO);
    String deleteTask(Long id);
}
