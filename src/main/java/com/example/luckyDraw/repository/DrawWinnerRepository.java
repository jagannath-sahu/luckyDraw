package com.example.luckyDraw.repository;

import com.example.luckyDraw.entity.DrawWinner;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DrawWinnerRepository
        extends JpaRepository<DrawWinner, Long> {

    @Query("""
        select dw.user.id
        from DrawWinner dw
        where dw.paymentStatus = 'PAID'
        order by dw.selectedAt desc
        """)
    List<Long> findRecentPaidWinnerUserIds(Pageable pageable);


    @Query("""
        select dw from DrawWinner dw
        where dw.paymentStatus = 'PENDING'
        and dw.paymentDeadline < :now
        """)
    List<DrawWinner> findExpiredWinners(LocalDateTime now);
}

