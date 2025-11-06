package com.example.Task_Management_System.controller;

import com.example.Task_Management_System.dto.request.TaskRequest;
import com.example.Task_Management_System.dto.response.TaskResponse;
import com.example.Task_Management_System.model.TaskStatus;
import com.example.Task_Management_System.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService)
    {
        this.taskService = taskService;
    }

    // Create Task
    @PostMapping
    public ResponseEntity<TaskResponse> create(@RequestBody @Valid TaskRequest taskRequest)
    {
        TaskResponse taskResponse = taskService.createTask(taskRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponse);
    }

    // Get All Tasks
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAll()
    {
        List<TaskResponse> responseList = taskService.getAll();
        return ResponseEntity.ok(responseList);
    }

    // Get Task By ID
    @GetMapping("/{id}")
    public ResponseEntity<Optional<TaskResponse>> getById(@PathVariable("id") Long id)
    {
        Optional<TaskResponse> taskResponse = taskService.findById(id);
        return ResponseEntity.ok(taskResponse);
    }

    // Update Task
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(
            @RequestBody @Valid TaskRequest taskRequest,
            @PathVariable("id") Long id)
    {
        TaskResponse updatedTask = taskService.updateTask(taskRequest, id);
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status")
    public ResponseEntity<List<TaskResponse>> getByStatus(@RequestParam(name = "status") TaskStatus status)
    {
        System.out.println("Received status param: " + status); // Debug

        List<TaskResponse> list= taskService.getByStatus(status);
        if (list.isEmpty())
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }


}
