package com.taskmanager.mapper;

import com.taskmanager.dto.*;
import com.taskmanager.entity.Project;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;

import java.util.stream.Collectors;

public class EntityMapper {

    // User -> UserResponse
    public static UserResponse mapUser(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

    // Project -> ProjectResponse
    public static ProjectResponse mapProject(Project project) {

        return ProjectResponse.builder()
                .id(project.getId())
                .name(project.getName())
                .description(project.getDescription())
                .admin(mapUser(project.getAdmin()))
                .members(
                        project.getMembers()
                                .stream()
                                .map(EntityMapper::mapUser)
                                .collect(Collectors.toList())
                )
                .build();
    }

    // Task -> TaskResponse
    public static TaskResponse mapTask(Task task) {

        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .dueDate(task.getDueDate())
                .priority(task.getPriority())
                .status(task.getStatus())
                .assignedUser(
                        mapUser(task.getAssignedUser())
                )
                .projectId(
                        task.getProject().getId()
                )
                .build();
    }
}