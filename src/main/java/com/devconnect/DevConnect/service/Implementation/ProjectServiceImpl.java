package com.devconnect.DevConnect.service.Implementation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.Interface.ProjectService;

import java.util.List;

@Service 
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project getProjectById(Long projectId) {
        return projectRepository.findById(projectId).orElse(null);
    }

    @Override
    public List<Project> getProjectsByCategory(String category) {
        return projectRepository.findProjectsByCategory(category);
    }

    @Override
    @Transactional
    public Project createProject(Project newProject) {
        newProject.setProjectId(null);
        return projectRepository.save(newProject);
    }

    @Override
    @Transactional
    public Project updateProject(Long projectId, Project updatedProject) {
        if (!projectRepository.existsById(projectId)) {
            return null;
        }
        updatedProject.setProjectId(projectId);
        return projectRepository.save(updatedProject);
    }

    @Override
    @Transactional
    public Project deleteProject(Long projectId) {
        return projectRepository.findById(projectId).map(project -> {
            projectRepository.delete(project);
            return project;
        }).orElse(null);
    }

    @Override
    public List<Project> getProjectsByDeveloper(Long developerId) {
        return projectRepository.findProjectsByDeveloper(developerId);
    }
}
