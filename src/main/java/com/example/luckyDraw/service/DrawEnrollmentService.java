package com.example.luckyDraw.service;

import com.example.luckyDraw.dto.DrawEnrollRequest;
import com.example.luckyDraw.entity.DrawParticipant;
import com.example.luckyDraw.entity.LuckyDrawEvent;
import com.example.luckyDraw.entity.UserRegistration;
import com.example.luckyDraw.repository.DrawParticipantRepository;
import com.example.luckyDraw.repository.DrawWinnerRepository;
import com.example.luckyDraw.repository.LuckyDrawEventRepository;
import com.example.luckyDraw.repository.UserRegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DrawEnrollmentService {

    private final UserRegistrationRepository userRepo;
    private final LuckyDrawEventRepository drawRepo;
    private final DrawParticipantRepository participantRepo;
    private final DrawWinnerRepository winnerRepo;
    private final StringRedisTemplate redis;

    private static final String LAST5_SET_KEY = "last5_winners_set";

    @Transactional
    public void enroll(DrawEnrollRequest req) {

        // ---------- hash aadhar ----------
        String hash = org.apache.commons.codec.digest.DigestUtils
                .sha256Hex(req.getAadharNumber());

        UserRegistration user = userRepo.findByAadharHash(hash)
                .orElseThrow(() -> new RuntimeException("User not registered"));

        LuckyDrawEvent draw = drawRepo.findById(req.getDrawId())
                .orElseThrow(() -> new RuntimeException("Draw not found"));

        // ---------- duplicate enrollment check ----------
        if (participantRepo.existsByDrawIdAndUserId(draw.getId(), user.getId())) {
            throw new RuntimeException("Already enrolled");
        }

        // ---------- last 5 winner exclusion (Redis fast path) ----------
        Boolean inLast5 = redis.opsForSet()
                .isMember(LAST5_SET_KEY, user.getId().toString());

        if (Boolean.TRUE.equals(inLast5)) {
            throw new RuntimeException("User won in last 5 draws — not eligible");
        }

        // ---------- DB fallback safety check ----------
        List<Long> last5Db = winnerRepo
                .findRecentPaidWinnerUserIds(PageRequest.of(0, 5));

        if (last5Db.contains(user.getId())) {
            throw new RuntimeException("User excluded by DB last5 rule");
        }

        // ---------- create participant ----------
        DrawParticipant p = new DrawParticipant();
        p.setDraw(draw);
        p.setUser(user);
        p.setEligible(true);
        p.setCreatedAt(LocalDateTime.now());

        participantRepo.save(p);

        // ---------- Redis eligible count ----------
        String key = "draw:" + draw.getId() + ":eligible_count";
        redis.opsForValue().increment(key);

    }
}

