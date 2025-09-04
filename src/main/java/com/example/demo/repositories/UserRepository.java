package com.example.demo.repositories;


import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.User;
@Repository
public interface UserRepository extends MongoRepository<User,String> {

    public Optional<User> findByEmail(String email);
    public Optional<User> findByUsername(String username);
    public boolean existsByEmail(String email);
    public boolean existsByUsername(String username);
   
}
