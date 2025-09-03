package com.rana.portfolio.backend.controller;

import com.rana.portfolio.backend.Entity.Project;
import com.rana.portfolio.backend.Repo.ProjectRepo;

@org.springframework.web.bind.annotation.RestController
@org.springframework.web.bind.annotation.RequestMapping("/api/projects")
@lombok.RequiredArgsConstructor
class ProjectController {
    private final ProjectRepo repo;

    @org.springframework.web.bind.annotation.GetMapping
    public java.util.List<Project> list(@org.springframework.web.bind.annotation.RequestParam(required=false) java.lang.Boolean featured) {
        if (featured == null) return repo.findAll();
        return repo.findByFeatured(featured);
    }

    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @org.springframework.web.bind.annotation.PostMapping
    public Project create(@org.springframework.web.bind.annotation.RequestBody Project p) {
        p.setId(null);
        var now = java.time.Instant.now();
        p.setCreatedAt(now); p.setUpdatedAt(now);
        return repo.save(p);
    }

    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @org.springframework.web.bind.annotation.PutMapping("/{id}")
    public Project update(@org.springframework.web.bind.annotation.PathVariable String id, @org.springframework.web.bind.annotation.RequestBody Project p) {
        p.setId(id); p.setUpdatedAt(java.time.Instant.now());
        return repo.save(p);
    }

    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    @org.springframework.web.bind.annotation.DeleteMapping("/{id}")
    public void delete(@org.springframework.web.bind.annotation.PathVariable String id) {
        repo.deleteById(id);
    }
}
