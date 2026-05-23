package com.taskmanager.service;

import com.taskmanager.dto.CreateTaskRequest;
import com.taskmanager.dto.UpdateTaskStatusRequest;
import com.taskmanager.entity.Project;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import com.taskmanager.repository.ProjectRepository;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    private final ProjectRepository projectRepository;

    private final UserRepository userRepository;

    // Create Task
    public Task createTask(
            CreateTaskRequest request,
            Authentication authentication
    ) {

        // Current logged-in user
        User currentUser = userRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        // Find project
        Project project = projectRepository.findById(
                request.getProjectId()
        ).orElseThrow(() ->
                new RuntimeException("Project not found"));

        // Check membership
        if (!project.getMembers().contains(currentUser)) {

            throw new RuntimeException(
                    "You are not a member of this project"
            );
        }

        // Find assigned user
        User assignedUser = currentUser;

        // Assigned user must belong to project
        if (!project.getMembers().contains(assignedUser)) {

            throw new RuntimeException(
                    "Assigned user is not project member"
            );
        }

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .dueDate(request.getDueDate())
                .priority(request.getPriority())
                .status(request.getStatus())
                .assignedUser(assignedUser)
                .project(project)
                .build();

        return taskRepository.save(task);
    }

    // Get project tasks
    public List<Task> getProjectTasks(
            Long projectId,
            Authentication authentication
    ) {

        User currentUser = userRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        // Only members can view tasks
        if (!project.getMembers().contains(currentUser)) {

            throw new RuntimeException(
                    "Access denied"
            );
        }

        return taskRepository.findByProject(project);
    }

    // Update task status
    public Task updateTaskStatus(
            Long taskId,
            UpdateTaskStatusRequest request,
            Authentication authentication
    ) {

        User currentUser = userRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new RuntimeException("Task not found"));

        // Only assigned user can update status
        if (!task.getAssignedUser().getId()
                .equals(currentUser.getId())) {

            throw new RuntimeException(
                    "Only assigned user can update task"
            );
        }

        task.setStatus(request.getStatus());

        return taskRepository.save(task);
    }

    // Delete task
    public String deleteTask(
            Long taskId,
            Authentication authentication
    ) {

        User currentUser = userRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new RuntimeException("Task not found"));

        // Only project admin can delete
        if (!task.getProject().getAdmin().getId()
                .equals(currentUser.getId())) {

            throw new RuntimeException(
                    "Only project admin can delete task"
            );
        }

        taskRepository.delete(task);

        return "Task deleted successfully";
    }


}