package com.example.Task_Management_System.dto.response;

import com.example.Task_Management_System.model.TaskStatus;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {


    private String title;
    private  String description;
    private TaskStatus status;
    private LocalDateTime createdAt;

}
