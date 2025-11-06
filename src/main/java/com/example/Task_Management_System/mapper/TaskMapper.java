package com.example.Task_Management_System.mapper;

import com.example.Task_Management_System.dto.request.TaskRequest;
import com.example.Task_Management_System.dto.response.TaskResponse;
import com.example.Task_Management_System.model.Task;
import com.example.Task_Management_System.model.Task.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TaskMapper {

    public  Task toEntity (TaskRequest taskRequest)
    {

        return Task.builder().title(taskRequest.getTitle())
                .description(taskRequest.getDescription())
                .createdAt( LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .taskStatus(taskRequest.getTaskStatus())
                .build();
    }

    public TaskResponse toDto(Task task)
    {
        return TaskResponse.builder()
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getTaskStatus())
                .createdAt(task.getCreatedAt())
                .build();
    }


}
