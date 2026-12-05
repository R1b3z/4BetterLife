package dev.afonsoribeiro.betterlifeapi.hydration;

import java.util.List;

public record DailyHidrationResponse(int totalAmountMl, List<WaterLog> logs) {
}
