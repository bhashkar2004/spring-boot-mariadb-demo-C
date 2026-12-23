package com.example.project.controller;

import com.example.project.entity.Project;
import com.example.project.repository.ProjectRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectRepository repository;
    public ProjectController(ProjectRepository repository) { this.repository = repository; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Project create(@RequestBody Project request) { return repository.save(request); }
    @GetMapping public List<Project> findAll() { return repository.findAll(); }
    @GetMapping("/{id}")
    public Project findById(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found: " + id)); }
    @PutMapping("/{id}")
    public Project update(@PathVariable Long id, @RequestBody Project request) {
        Project current = findById(id);
        current.setName(request.getName());
        current.setDescription(request.getDescription());
        current.setStatus(request.getStatus());
        current.setEmployeeId(request.getEmployeeId());
        current.setDepartmentId(request.getDepartmentId());
        return repository.save(current);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found: " + id); repository.deleteById(id); }
}
