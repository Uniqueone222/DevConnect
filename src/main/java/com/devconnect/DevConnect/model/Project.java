package com.devconnect.DevConnect.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private Long projectId;

    @Column(nullable = false)
    private String name;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "project_assigned_developers",
            joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "developer_id")
    private HashSet<Long> assignedDevelopers;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    private String description;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "project_categories",
            joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "category")
    private List<String> categories;

    private String status;
    private String priority;
    private String Deadline;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "project_tech_stack",
            joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "technology")
    private List<String> techStack;

    public Project() {
    }

    public Project(Long projectId, String name, String description, List<String> categories, String status, String priority, String deadline, List<String> techStack) {
        this.projectId = projectId;
        this.name = name;
        this.description = description;
        this.categories = categories;
        this.status = status;
        this.priority = priority;
        Deadline = deadline;
        this.techStack = techStack;
        this.assignedDevelopers = new HashSet<>();
        createdAt = LocalDateTime.now();
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public HashSet<Long> getAssignedDevelopers() {
        return assignedDevelopers;
    }
    public void setAssignedDevelopers(HashSet<Long> assignedDevelopers) {
        this.assignedDevelopers = assignedDevelopers == null ? new HashSet<>() : new HashSet<>(assignedDevelopers);
    }
    public void addAssignedDevelopers(List<Long> assignedDevelopers) {
        if(this.assignedDevelopers == null) {
            this.assignedDevelopers = new HashSet<>();
        }
        this.assignedDevelopers.addAll(assignedDevelopers);
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public List<String> getCategories() {
        return categories;
    }
    public void setCategories(List<String> categories) {
        this.categories = categories;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public String getDeadline() {
        return Deadline;
    }
    public void setDeadline(String deadline) {
        Deadline = deadline;
    }
    public List<String> getTechStack() {
        return techStack;
    }
    public void setTechStack(List<String> techStack) {
        this.techStack = techStack;
    }
    public void addTechStack(List<String> techStack) {
        if(this.techStack == null) {
            this.techStack = new ArrayList<>();
        }
        this.techStack.addAll(techStack);
    }
}   
