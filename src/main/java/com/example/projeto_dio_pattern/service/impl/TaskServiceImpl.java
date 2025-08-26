package com.example.projeto_dio_pattern.service.impl;

import com.example.projeto_dio_pattern.dto.TaskDTO;
import com.example.projeto_dio_pattern.model.TaskModel;
import com.example.projeto_dio_pattern.repository.TaskRepository;
import com.example.projeto_dio_pattern.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {
    @Autowired
    private TaskRepository taskRepository;

    @Override
    public TaskModel createTask(TaskDTO taskDTO) {
        TaskModel taskModel = new TaskModel(taskDTO.getTitle(), taskDTO.getDescription(), taskDTO.isStatus(), taskDTO.getCategory());
        return taskRepository.save(taskModel);
    }

    @Override
    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(task -> new TaskDTO(
                        task.getTitle(),
                        task.getDescription(),
                        task.isStatus(),
                        task.getCategory())
                ).collect(Collectors.toList());
    }

    @Override
    public Optional<TaskDTO> taskById(Long id) {
        return taskRepository.findById(id)
                .map(task -> new TaskDTO(
                        task.getTitle(),
                        task.getDescription(),
                        task.isStatus(),
                        task.getCategory()
                ));
    }

    @Override
    public TaskModel updateTask(Long id, TaskDTO taskDTO) {
        Optional<TaskModel> existingTask = taskRepository.findById(id);
        if (existingTask.isPresent()) {
            TaskModel taskToUpdate = existingTask.get();
            taskToUpdate.setTitle(taskDTO.getTitle());
            taskToUpdate.setDescription(taskDTO.getDescription());
            taskToUpdate.setStatus(taskDTO.isStatus());
            taskToUpdate.setCategory(taskDTO.getCategory());
            return taskRepository.save(taskToUpdate);
        }

        return null;
    }

    @Override
    public String deleteTask(Long id) {
        Optional<TaskModel> existingTask = taskRepository.findById(id);
        if (existingTask.isPresent()) {
            taskRepository.deleteById(id);
            return "deletado com sucesso";
        }
        return "Task not found";
    }
}
