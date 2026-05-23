package com.taskmanager.controller;

import com.taskmanager.dto.AddMemberRequest;
import com.taskmanager.dto.CreateProjectRequest;
import com.taskmanager.dto.ProjectResponse;
import com.taskmanager.entity.Project;
import com.taskmanager.service.ProjectService;
import lombok.RequiredArgsConstructor;
import com.taskmanager.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    // Create project
    @PostMapping
    public ProjectResponse createProject(
            @RequestBody CreateProjectRequest request,
            Authentication authentication
    ) {

        return projectService.createProject(
                request,
                authentication
        );
    }

    // Get my projects
    @GetMapping
    public List<Project> getMyProjects(
            Authentication authentication
    ) {

        return projectService.getMyProjects(authentication);
    }

    // Add member
    @PostMapping("/{projectId}/members")
    public Project addMember(
            @PathVariable Long projectId,
            @RequestBody AddMemberRequest request,
            Authentication authentication
    ) {

        return projectService.addMember(
                projectId,
                request,
                authentication
        );
    }
    // Get project members
    @GetMapping("/{projectId}/members")
    public List<User> getProjectMembers(
            @PathVariable Long projectId,
            Authentication authentication
    ) {

        return projectService.getProjectMembers(
                projectId,
                authentication
        );
    }
}