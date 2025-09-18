package com.example.demo;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*") // allow frontend
public class ProjectController {

 private final ProjectRepository repo;

 public ProjectController(ProjectRepository repo) {
     this.repo = repo;
 }

//ProjectController.java
@PostMapping
public ResponseEntity<?> saveProject(@RequestBody Project project) {
  // Check Unique ID
  if (project.getUniqueId() != null && repo.findByUniqueId(project.getUniqueId()).isPresent()) {
      return ResponseEntity.badRequest().body(Map.of("error", "Unique ID already exists"));
  }

  // Check WBS (for now assume Title = project name, WBS unique within it)
  if (project.getWbs() != null && project.getTitle() != null) {
      if (repo.findByWbsAndTitle(project.getWbs(), project.getTitle()).isPresent()) {
          return ResponseEntity.badRequest().body(Map.of("error", "WBS already exists in this project"));
      }
  }

  Project saved = repo.save(project);
  return ResponseEntity.ok(saved);
}

 @GetMapping
 public List<Project> getAllProjects() {
     return repo.findAll();
 }
}
