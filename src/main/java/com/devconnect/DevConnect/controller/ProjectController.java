package com.devconnect.DevConnect.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.devconnect.DevConnect.model.Project;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    @GetMapping
    public ResponseEntity<String> getAllProjects() {

        return ResponseEntity.ok("List of projects");
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getProjectById(@PathVariable Long id) {
        return ResponseEntity.ok("Project with ID: " + id);
    }

    @PostMapping
    public ResponseEntity<String> createProject(@RequestBody String project) {
        return ResponseEntity.status(HttpStatus.CREATED).body("Project created: " + project);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProject(@PathVariable Long id, @RequestBody String project) {
        return ResponseEntity.ok("Project with ID: " + id + " updated to: " + project);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable Long id) {
        return ResponseEntity.ok("Project with ID: " + id + " deleted");
    }
}
