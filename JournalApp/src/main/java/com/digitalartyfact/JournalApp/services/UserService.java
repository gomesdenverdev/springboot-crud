package com.digitalartyfact.JournalApp.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digitalartyfact.JournalApp.entities.User;
import com.digitalartyfact.JournalApp.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public Optional<User> getById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> getByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User create(User entry) {
        var user = new User();
        user.setUsername(entry.getUsername());
        user.setPassword(entry.getPassword());

        return userRepository.save(user);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    public boolean update(Long id, User data) {
        var user = userRepository.findById(data.getId());

        if (user.isEmpty() || user.get().getId() != id) {
            return false;
        }

        user.get().setPassword(data.getPassword());

        userRepository.save(user.get());

        return true;
    }
}
