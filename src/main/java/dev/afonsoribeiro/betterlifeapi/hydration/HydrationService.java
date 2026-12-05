package dev.afonsoribeiro.betterlifeapi.hydration;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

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

    List<WaterLog> findAll(){
        return waterLogRepository.findAll();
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
        waterLogRepository.deleteByIdAndUserId(id, userId);
    }

}
