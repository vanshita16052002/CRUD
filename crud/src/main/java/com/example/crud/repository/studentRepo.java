package com.example.crud.repository;

import com.example.crud.entity.studentEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentRepo extends MongoRepository<studentEntity, String> {
}
