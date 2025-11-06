package com.example.Task_Management_System.service;
import com.example.Task_Management_System.dto.request.TaskRequest;
import com.example.Task_Management_System.dto.response.TaskResponse;
import com.example.Task_Management_System.mapper.TaskMapper;
import com.example.Task_Management_System.model.Task;
import com.example.Task_Management_System.model.TaskStatus;
import com.example.Task_Management_System.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository , TaskMapper taskMapper)
    {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    public TaskResponse createTask(TaskRequest taskRequest)
    {
        Task task = taskMapper.toEntity(taskRequest);
        Task savedTask = taskRepository.save(task);
        return taskMapper.toDto(savedTask);
    }

    public List<TaskResponse> getAll()
    {
        List<Task> taskList = taskRepository.findAll();

        return   taskList.stream()
                .map(taskMapper::toDto)
                .collect(Collectors.toList());


    }

    public Optional<TaskResponse> findById(Long id) {
        return taskRepository.findById(id)
                .map(taskMapper::toDto);
    }

    public TaskResponse updateTask( TaskRequest taskRequest , Long id) {

        Task existingTask = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("not found"));
        if (existingTask == null)
                return new TaskResponse();

        // mapping
        existingTask.setTitle(taskRequest.getTitle());
        existingTask.setDescription(taskRequest.getDescription());
        existingTask.setTaskStatus(taskRequest.getTaskStatus());
        existingTask.setUpdatedAt(LocalDateTime.now());

        return taskMapper.toDto(existingTask);
    }

    public void deleteTask(Long id) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + id));

        taskRepository.delete(existingTask);
    }
    public List<TaskResponse> getByStatus(TaskStatus status) {
        List<Task> taskList = taskRepository.findByTaskStatus(status);

        return taskList.stream().map(taskMapper::toDto).collect(Collectors.toList());
    }

}
