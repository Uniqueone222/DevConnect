package com.devconnect.DevConnect.service.Interface;
import com.devconnect.DevConnect.model.Project;
import java.util.List;
import org.springframework.http.ResponseEntity;
public interface ProjectService {
    public ResponseEntity<List<Project>> getAllProjects();
    public ResponseEntity<Project> getProjectById(Long projectId);
    public ResponseEntity<List<Project>> getProjectsByCategory(String category);
    public ResponseEntity<Project> createProject(Project newProject);
    public ResponseEntity<Project> updateProject(Long projectId, Project updatedProject);
    public ResponseEntity<Project> deleteProject(Long projectId);
    public ResponseEntity<List<Project>> getProjectsByDeveloper(Long developerId);
}
