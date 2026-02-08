package com.example.luckyDraw.repository;

import com.example.luckyDraw.entity.DrawParticipant;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DrawParticipantRepository
        extends JpaRepository<DrawParticipant, Long> {

    long countByDrawIdAndEligibleTrue(Long drawId);

    boolean existsByDrawIdAndUserId(Long drawId, Long userId);

    @Query("""
       select dp from DrawParticipant dp
       where dp.draw.id = :drawId
       and dp.eligible = true
       order by dp.id
       """)
    List<DrawParticipant> findEligiblePage(Long drawId, Pageable pageable);
}

