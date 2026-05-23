package com.taskmanager.repository;

import com.taskmanager.entity.Project;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import com.taskmanager.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository
        extends JpaRepository<Task, Long> {

    List<Task> findByProject(Project project);

    List<Task> findByAssignedUser(User user);

    List<Task> findByStatus(TaskStatus status);

    long countByProjectId(Long projectId);

    long countByProjectIdAndStatus(
            Long projectId,
            TaskStatus status
    );

    long countByProjectIdAndDueDateBefore(
            Long projectId,
            LocalDate date
    );
}