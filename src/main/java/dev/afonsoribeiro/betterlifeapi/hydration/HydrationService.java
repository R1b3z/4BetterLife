package dev.afonsoribeiro.betterlifeapi.hydration;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@Service
public class HydrationService {

    private final WaterLogRepository waterLogRepository;

    HydrationService(WaterLogRepository waterLogRepository) {
        this.waterLogRepository = waterLogRepository;
    }

    public WaterLog create(LogWaterRequest request, UUID userId){
        return waterLogRepository.save(new WaterLog(userId, request.amountMl(), Instant.now()));
    }

    List<WaterLog> findAllByUserId(UUID userId){
        return waterLogRepository.findAllByUserIdOrderByLoggedAtDesc(userId);
    }

    public DailyHidrationResponse getTodaySummary(UUID userId){
        LocalDate today = LocalDate.now(ZoneOffset.UTC);

        Instant start = today.atStartOfDay(ZoneOffset.UTC).toInstant();
        Instant end = today.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();

        List<WaterLog> logs = waterLogRepository.findAllByUserIdAndLoggedAtBetween(userId, start, end.minusNanos(1));

        int total = logs.stream().mapToInt(WaterLog::getAmountMl).sum();

        return new DailyHidrationResponse(total, logs);
    }

    @Transactional
    public void delete(UUID id, UUID userId){
        long deleted = waterLogRepository.deleteByIdAndUserId(id, userId);
        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Water log not found");
        }
    }

}
