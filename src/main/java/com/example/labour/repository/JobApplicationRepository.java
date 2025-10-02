package com.example.labour.repository;

import com.example.labour.model.JobApplication;
import com.example.labour.model.User;
import com.example.labour.model.Job;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByWorker(User worker);
    List<JobApplication> findByJob(Job job);
}


