package com.edutech.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.edutech.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

     // Add the required code here!
}
