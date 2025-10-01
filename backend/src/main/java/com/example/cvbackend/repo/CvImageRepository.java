package com.example.cvbackend.repo;

import com.example.cvbackend.model.CvImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CvImageRepository extends JpaRepository<CvImage, UUID> {
    List<CvImage> findByCvIdOrderBySortOrderAsc(UUID cvId);
    void deleteByCvId(UUID cvId);
}
