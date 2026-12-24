package com.chanith.Learning.Management.System.Service;

import com.chanith.Learning.Management.System.Model.User;
import com.chanith.Learning.Management.System.Repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public Optional<User> getById(Long id) {
        return repo.findById(id);
    }

    public Optional<User> getByEmail(String email) {
        return repo.findByEmail(email);
    }

    public List<User> getByName(String name) {
        return repo.findUsersByName(name);
    }

    public List<User> getByRole(String role) {
        return repo.findUsersByRole(role);
    }

    public User createUser(User user) {
        user.setId(null);
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}
