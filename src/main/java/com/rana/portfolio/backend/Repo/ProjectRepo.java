package com.rana.portfolio.backend.Repo;


import com.rana.portfolio.backend.Entity.Project;
import com.rana.portfolio.backend.Entity.User;


public interface ProjectRepo extends org.springframework.data.mongodb.repository.MongoRepository<Project,String> {
    java.util.List<Project> findByFeatured(boolean featured);
}

