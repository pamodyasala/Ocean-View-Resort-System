package com.oceanview.ocean_view_resort.repository;

import com.oceanview.ocean_view_resort.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}