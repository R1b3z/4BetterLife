package dev.afonsoribeiro.betterlifeapi.hydration;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public record LogWaterRequest(
        @NotNull
        @Positive
        Integer amountMl
) {}
