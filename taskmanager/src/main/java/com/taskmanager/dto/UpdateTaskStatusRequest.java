package com.taskmanager.dto;

import com.taskmanager.enums.TaskStatus;
import lombok.Data;

@Data
public class UpdateTaskStatusRequest {

    private TaskStatus status;
}