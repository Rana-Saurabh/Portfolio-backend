package com.rana.portfolio.backend.Repo;


import com.rana.portfolio.backend.Entity.Project;
import com.rana.portfolio.backend.Entity.User;

import java.util.Optional;


public interface UserRepo extends org.springframework.data.mongodb.repository.MongoRepository<User,String> {
    Optional<User> findByEmail(String email);
}

