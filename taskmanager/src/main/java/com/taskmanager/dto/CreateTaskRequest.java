package com.taskmanager.dto;

import com.taskmanager.enums.Priority;
import com.taskmanager.enums.TaskStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateTaskRequest {

    private String title;

    private String description;

    private LocalDate dueDate;

    private Priority priority;

    private TaskStatus status;

    private Long assignedUserId;

    private Long projectId;
}