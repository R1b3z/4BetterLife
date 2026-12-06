package dev.afonsoribeiro.betterlifeapi.hydration;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

interface WaterLogRepository extends JpaRepository<WaterLog, UUID> {

    // Personalized Queries
    long deleteByIdAndUserId(UUID id, UUID userId);

    List<WaterLog> findAllByUserIdAndLoggedAtBetween(UUID userId, Instant start, Instant end);

    List<WaterLog> findAllByUserIdOrderByLoggedAtDesc(UUID userId);

}