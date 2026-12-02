package com.devconnect.DevConnect.model;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
public class Project {
    private Long id;
    private String name;
    private HashSet<Long> assignedDevelopers;
    private LocalDateTime createdAt;
    private String description;
    private List<String> categories;
    private String status;
    private String priority;
    private String Deadline;
    private List<String> techStack;

    public Project(Long id, String name, String description, List<String> categories, String status, String priority, String deadline, List<String> techStack) {
        this.id = id;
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
