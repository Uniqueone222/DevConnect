package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    @Query("SELECT DISTINCT p FROM Project p JOIN p.categories c WHERE c = :category")
    List<Project> findProjectsByCategory(@Param("category") String category);

    @Query("SELECT DISTINCT p FROM Project p JOIN p.assignedDevelopers d WHERE d = :developerId")
    List<Project> findProjectsByDeveloper(@Param("developerId") Long developerId);
}
