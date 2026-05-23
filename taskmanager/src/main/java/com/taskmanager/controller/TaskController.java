package com.taskmanager.controller;

import com.taskmanager.dto.CreateTaskRequest;
import com.taskmanager.dto.UpdateTaskStatusRequest;
import com.taskmanager.entity.Task;
import com.taskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    // Create Task
    @PostMapping
    public Task createTask(
            @RequestBody CreateTaskRequest request,
            Authentication authentication
    ) {

        return taskService.createTask(
                request,
                authentication
        );
    }

    // Get Project Tasks
    @GetMapping("/project/{projectId}")
    public List<Task> getProjectTasks(
            @PathVariable Long projectId,
            Authentication authentication
    ) {

        return taskService.getProjectTasks(
                projectId,
                authentication
        );
    }

    // Update Task Status
    @PutMapping("/{taskId}/status")
    public Task updateTaskStatus(
            @PathVariable Long taskId,
            @RequestBody UpdateTaskStatusRequest request,
            Authentication authentication
    ) {

        return taskService.updateTaskStatus(
                taskId,
                request,
                authentication
        );
    }

    // Delete Task
    @DeleteMapping("/{taskId}")
    public String deleteTask(
            @PathVariable Long taskId,
            Authentication authentication
    ) {

        return taskService.deleteTask(
                taskId,
                authentication
        );
    }
}