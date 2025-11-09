package com.yashradadiya.societymanager.repository;
import com.yashradadiya.societymanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User,Long>{}
