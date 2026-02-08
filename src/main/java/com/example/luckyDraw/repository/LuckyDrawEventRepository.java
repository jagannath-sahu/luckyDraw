package com.example.luckyDraw.repository;

import com.example.luckyDraw.entity.DrawStatus;
import com.example.luckyDraw.entity.LuckyDrawEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LuckyDrawEventRepository extends JpaRepository<LuckyDrawEvent, Long> {
    List<LuckyDrawEvent> findByStatus(DrawStatus status);
}

