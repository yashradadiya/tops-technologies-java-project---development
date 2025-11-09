package com.yashradadiya.societymanager.repository;
import com.yashradadiya.societymanager.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EventRepository extends JpaRepository<Event,Long>{}
