package com.taskmanager.service;

import com.taskmanager.dto.DashboardResponse;
import com.taskmanager.entity.Project;
import com.taskmanager.entity.User;
import com.taskmanager.enums.TaskStatus;
import com.taskmanager.repository.ProjectRepository;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TaskRepository taskRepository;

    private final ProjectRepository projectRepository;

    private final UserRepository userRepository;

    public DashboardResponse getProjectDashboard(
            Long projectId,
            Authentication authentication
    ) {

        // Current user
        User currentUser = userRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        // Find project
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        // Only members can access dashboard
        if (!project.getMembers().contains(currentUser)) {

            throw new RuntimeException(
                    "Access denied"
            );
        }

        long totalTasks =
                taskRepository.countByProjectId(projectId);

        long completedTasks =
                taskRepository.countByProjectIdAndStatus(
                        projectId,
                        TaskStatus.DONE
                );

        long pendingTasks =
                taskRepository.countByProjectIdAndStatus(
                        projectId,
                        TaskStatus.TODO
                );

        long inProgressTasks =
                taskRepository.countByProjectIdAndStatus(
                        projectId,
                        TaskStatus.IN_PROGRESS
                );

        long overdueTasks =
                taskRepository.countByProjectIdAndDueDateBefore(
                        projectId,
                        LocalDate.now()
                );

        return new DashboardResponse(
                totalTasks,
                completedTasks,
                pendingTasks,
                inProgressTasks,
                overdueTasks
        );
    }
}