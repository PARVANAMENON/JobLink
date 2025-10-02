package com.example.labour.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ratings")
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "rater_id")
    private User rater; // employer usually

    @ManyToOne(optional = false)
    @JoinColumn(name = "worker_id")
    private User worker; // worker rated

    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    @Column(nullable = false)
    private Integer score; // 1..5

    private String comment;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getRater() { return rater; }
    public void setRater(User rater) { this.rater = rater; }
    public User getWorker() { return worker; }
    public void setWorker(User worker) { this.worker = worker; }
    public Job getJob() { return job; }
    public void setJob(Job job) { this.job = job; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}


