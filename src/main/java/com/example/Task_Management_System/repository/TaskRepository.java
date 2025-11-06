package com.example.Task_Management_System.repository;

import com.example.Task_Management_System.model.Task;
import com.example.Task_Management_System.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task , Long> {

    List<Task> findByTaskStatus(TaskStatus taskStatus);

}

