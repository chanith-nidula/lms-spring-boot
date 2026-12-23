package com.chanith.Learning.Management.System.Service;

import com.chanith.Learning.Management.System.Model.User;
import com.chanith.Learning.Management.System.Repository.UserRepository;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    public final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public List<User> getByRole(String role) {
        return repo.findUsersByRole(role);
    }

    public Optional<User> getByEmail(String email) {
        return repo.findByEmail(email);
    }

}
