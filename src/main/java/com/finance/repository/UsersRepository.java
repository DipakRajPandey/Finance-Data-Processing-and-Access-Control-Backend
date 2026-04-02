package com.finance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finance.entity.Users;
@Repository
public interface UsersRepository extends JpaRepository<Users,Long> {
public Optional<Users> findByEmail(String email);
}
