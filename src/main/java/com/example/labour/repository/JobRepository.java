package com.example.labour.repository;

import com.example.labour.model.Job;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByLocationContainingIgnoreCase(String location);
    List<Job> findBySkillsRequiredContainingIgnoreCase(String skill);
}


