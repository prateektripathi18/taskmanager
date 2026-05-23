package com.taskmanager.service;

import com.taskmanager.dto.AddMemberRequest;
import com.taskmanager.dto.CreateProjectRequest;
import com.taskmanager.dto.ProjectResponse;
import com.taskmanager.entity.Project;
import com.taskmanager.entity.User;
import com.taskmanager.exception.ResourceNotFoundException;
import com.taskmanager.mapper.EntityMapper;
import com.taskmanager.repository.ProjectRepository;
import com.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    private final UserRepository userRepository;

    // Create project
    public ProjectResponse createProject(
            CreateProjectRequest request,
            Authentication authentication
    ) {

        User admin = userRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new ResourceNotFoundException("User not found"));

        Project project = Project.builder()
                .name(request.getName())
                .description(request.getDescription())
                .admin(admin)
                .build();

        project.getMembers().add(admin);

        Project savedProject =
                projectRepository.save(project);

        return EntityMapper.mapProject(savedProject);
    }

    public List<Project> getMyProjects(
            Authentication authentication
    ) {

        User user = userRepository.findByEmail(
                authentication.getName()
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        return projectRepository.findByMembersContaining(user);
    }

    // Add member
    public Project addMember(
            Long projectId,
            AddMemberRequest request,
            Authentication authentication
    ) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        // Only admin can add members
        if (!project.getAdmin().getEmail()
                .equals(authentication.getName())) {

            throw new RuntimeException(
                    "Only admin can add members"
            );
        }

        User user = userRepository.findByEmail(
                request.getEmail()
        ).orElseThrow(() ->
                new RuntimeException("User not found"));

        project.getMembers().add(user);

        return projectRepository.save(project);
    }
    // Get project members
    public List<User> getProjectMembers(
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

        // Only members can view members list
        if (!project.getMembers().contains(currentUser)) {

            throw new RuntimeException(
                    "Access denied"
            );
        }

        return project.getMembers();
    }
}