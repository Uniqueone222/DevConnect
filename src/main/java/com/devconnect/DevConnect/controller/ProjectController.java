package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.service.Interface.DeveloperService;
import com.devconnect.DevConnect.service.Interface.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.devconnect.DevConnect.model.Project;

import java.util.*;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
    
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {

        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        if(project==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(project);
    }

    @PostMapping
    public ResponseEntity<Project> createProject(@RequestBody Project project) {
        Project newProject = projectService.createProject(project);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProject);
    }

    @PostMapping("/developer/{id}")
    public ResponseEntity<List<Project>> getProjectsByDeveloper(@PathVariable Long id) {
        List<Project> projectsOfDeveloper = projectService.getProjectsByDeveloper(id);
        return ResponseEntity.ok(projectsOfDeveloper);
    }
    

    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id, @RequestBody Project project) {
        Project projectcheck = projectService.getProjectById(id);
        if(projectcheck==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Project updatedProject = projectService.updateProject(id, project);
        return ResponseEntity.ok(updatedProject);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Project> deleteProject(@PathVariable Long id) {
        Project deletedProject = projectService.deleteProject(id);
        if(deletedProject==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(deletedProject);
    }
}
