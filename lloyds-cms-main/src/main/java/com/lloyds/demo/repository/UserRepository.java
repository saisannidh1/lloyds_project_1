package com.lloyds.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lloyds.demo.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
