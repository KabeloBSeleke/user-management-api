package com.userapi.repository;

import com.userapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    //Find user by username:
    Optional<User> findByUsername(String username);

    //Find user by email address:
    Optional<User> findByEmail(String email);

    //Check if username exists
    boolean existsByUsername(String username);

    //Check if email exists
    boolean existsByEmail(String email);

    //Find all users by status
    List<User> findByStatus(User.UserStatus status);

    //Count users by status
    long countByStatus(User.UserStatus status);

    //Find user by f_name or l_name containing search term
    @Query("SELECT u FROM User u WHERE " +
            "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(u.username) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<User> findByNameContaining(@Param("searchTerm") String searchTerm);
}
