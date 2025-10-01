package com.example.cvbackend.repo;

import com.example.cvbackend.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SkillRepository extends JpaRepository<Skill, UUID> {
    List<Skill> findByCvIdAndCategoryOrderBySortOrderAsc(UUID cvId, String category);
    List<Skill> findByCvIdOrderByCategoryAscSortOrderAsc(UUID cvId);
    void deleteByCvId(UUID cvId);
}
