package com.example.cvbackend.repo;

import com.example.cvbackend.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, UUID> {
    List<Experience> findByCvIdOrderBySortOrderAsc(UUID cvId);
    void deleteByCvId(UUID cvId);
}
