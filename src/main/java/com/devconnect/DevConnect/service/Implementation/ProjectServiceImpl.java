package com.devconnect.DevConnect.service.Implementation;
import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.Interface.ProjectService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service 
public class ProjectServiceImpl implements ProjectService {
    // In Memory Storage
    // ConcurrentHashMap - Thread safe hashmap - safe for concurrent requests.
    private final Map<Long, Project> projectStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>(projectStore.values());
        if(projects.isEmpty()) {
            return new ArrayList<>();
        }
        return projects;
    }

    @Override
    public Project getProjectById(Long projectId) {
        if(!projectStore.containsKey(projectId)) {
            return null;
        }
        return projectStore.get(projectId);
    }

    @Override
    public List<Project> getProjectsByCategory(String category) {
        List<Project> projectsWithCategory = new ArrayList<>();
        for(Project project : projectStore.values()) {
            if (project.getCategories().contains(category)) {
                projectsWithCategory.add(project);
            }
        }
        return projectsWithCategory;
    }

    @Override
    public Project createProject(Project newProject) {
        Long newId = idCounter.getAndIncrement();
        newProject.setProjectId(newId);
        projectStore.put(newId, newProject);
        return newProject;
    }

    @Override
    public Project updateProject(Long projectId, Project updatedProject) {
        if(!projectStore.containsKey(projectId)) {
            return null;
        }
        updatedProject.setProjectId(projectId);
        projectStore.put(projectId, updatedProject);
        return updatedProject;
    }

    @Override
    public Project deleteProject(Long projectId) {
        Project deletedProject = projectStore.remove(projectId);
        return deletedProject;
    }

    @Override
    public List<Project> getProjectsByDeveloper(Long developerId) {
        List<Project> projectsWithDeveloper = new ArrayList<>();
        for(Project project : projectStore.values()) {
            if (project.getAssignedDevelopers().contains(developerId)) {
                projectsWithDeveloper.add(project);
            }
        }
        return projectsWithDeveloper;
    }
}
