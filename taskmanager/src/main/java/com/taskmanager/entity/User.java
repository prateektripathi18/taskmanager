package com.taskmanager.entity;

import com.taskmanager.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    // Projects created by this user
    @JsonIgnore
    @OneToMany(mappedBy = "admin")
    private List<Project> createdProjects = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "assignedUser")
    private List<Task> assignedTasks = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(mappedBy = "members")
    private List<Project> joinedProjects = new ArrayList<>();
}