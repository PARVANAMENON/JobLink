package com.example.labour.repository;

import com.example.labour.model.Rating;
import com.example.labour.model.User;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findByWorker(User worker);
}


