package com.example.cvbackend.repo;

import com.example.cvbackend.model.Cv;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CvRepository extends JpaRepository<Cv, UUID> {
    List<Cv> findByUserId(UUID userId);
    Optional<Cv> findByName(String name);
}