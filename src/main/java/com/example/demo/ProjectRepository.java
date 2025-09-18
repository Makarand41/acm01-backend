package com.example.demo;

// ProjectRepository.java
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    Optional<Project> findByUniqueId(String uniqueId);
    Optional<Project> findByWbsAndTitle(String wbs, String title); 
    // 👆 OR better: findByWbsAndId(projectId) if WBS belongs to a project entity
}
