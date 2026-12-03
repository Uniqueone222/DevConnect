package com.devconnect.DevConnect.service.Interface;
import com.devconnect.DevConnect.model.Project;
import java.util.List;
import org.springframework.http.ResponseEntity;
public interface ProjectService {
    public List<Project> getAllProjects();
    public Project getProjectById(Long projectId);
    public List<Project> getProjectsByCategory(String category);
    public Project createProject(Project newProject);
    public Project updateProject(Long projectId, Project updatedProject);
    public Project deleteProject(Long projectId);
    public List<Project> getProjectsByDeveloper(Long developerId);
}
