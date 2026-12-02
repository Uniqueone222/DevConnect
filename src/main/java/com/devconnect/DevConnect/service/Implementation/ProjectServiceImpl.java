package com.devconnect.DevConnect.service.Implementation;
import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.Interface.ProjectService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.concurrent.atomic.AtomicLong;

@Service 
public class ProjectServiceImpl implements ProjectService {
    // In Memory Storage
    // ConcurrentHashMap - Thread safe hashmap - safe for concurrent requests.
    private final Map<Long, Project> projectStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = new ArrayList<>(projectStore.values());
        if(projects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(projects);
    }

    @Override
    public ResponseEntity<Project> getProjectById(Long projectId) {
        if(!projectStore.containsKey(projectId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(projectStore.get(projectId));
    }

    @Override
    public ResponseEntity<List<Project>> getProjectsByCategory(String category) {
        List<Project> projectsWithCategory = new ArrayList<>();
        for(Project project : projectStore.values()) {
            if (project.getCategories().contains(category)) {
                projectsWithCategory.add(project);
            }
        }
        if(projectsWithCategory.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(projectsWithCategory);
    }

    @Override
    public ResponseEntity<Project> createProject(Project newProject) {
        Long newId = idCounter.getAndIncrement();
        newProject.setId(newId);
        projectStore.put(newId, newProject);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProject);
    }

    @Override
    public ResponseEntity<Project> updateProject(Long projectId, Project updatedProject) {
        if(!projectStore.containsKey(projectId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        updatedProject.setId(projectId);
        projectStore.put(projectId, updatedProject);
        return ResponseEntity.ok(updatedProject);
    }

    @Override
    public ResponseEntity<Project> deleteProject(Long projectId) {
        Project deletedProject = projectStore.remove(projectId);
        if (deletedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(deletedProject);
    }

    @Override
    public ResponseEntity<List<Project>> getProjectsByDeveloper(Long developerId) {
        List<Project> projectsWithDeveloper = new ArrayList<>();
        for(Project project : projectStore.values()) {
            if (project.getAssignedDevelopers().contains(developerId)) {
                projectsWithDeveloper.add(project);
            }
        }
        if(projectsWithDeveloper.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(projectsWithDeveloper);
    }
}
