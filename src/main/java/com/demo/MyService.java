package com.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyService {
    private Repository repository;

    @Autowired
    public MyService(Repository repository) {
        this.repository = repository;
    }

    public List<User> getUsers() {
        return repository.findAll();
    }

    public void addUser(User user) {
        repository.save(user);
    }

    public boolean deleteUserById(int id) {
        try {
            repository.deleteById(id);
            return true;
        }
        catch (EmptyResultDataAccessException e) {
            return false;
        }
    }
}
