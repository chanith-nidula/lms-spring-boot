package com.chanith.Learning.Management.System.Repository;

import com.chanith.Learning.Management.System.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    List<User> findUsersByName(String name);

    List<User> findUsersByRole(String role);

    Optional<User> findByEmail(String email);


}
