package com.eduardofonseca.workshopmongo.services;

import com.eduardofonseca.workshopmongo.UserRepository;
import com.eduardofonseca.workshopmongo.domain.User;
import com.eduardofonseca.workshopmongo.services.exception.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public List<User> findAll() {
        return repo.findAll();
    }

    public User findById(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Object not found"));
    }
}
