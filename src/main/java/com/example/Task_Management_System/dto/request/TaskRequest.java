package com.example.Task_Management_System.dto.request;

import com.example.Task_Management_System.model.TaskStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequest {

   @NotBlank(message = "title can be not blank")
   @Size(min = 3  , max = 100 , message = "title must be between 3-100 lenght")
    private String title;

   @NotBlank(message = "desc can be not blank")
   @Size(max = 500, message = "Description can be up to 500 characters")
   private String description;


   @NotNull(message = "status is required")
    private TaskStatus taskStatus; // ENUM
}
