package com.eduardofonseca.workshopmongo.repository;

import com.eduardofonseca.workshopmongo.domain.Post;
import com.eduardofonseca.workshopmongo.domain.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends MongoRepository<Post, String> {
}
