package dev.afonsoribeiro.betterlifeapi.hydration;

import jakarta.persistence.*;
import org.jspecify.annotations.NonNull;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "water_logs")
public class WaterLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @Column(nullable = false)
    private UUID userId;


    @Column(nullable = false)
    private int amountMl;


    private Instant loggedAt;



    protected WaterLog() {}

    public WaterLog(UUID userId, int amountMl, @NonNull Instant loggedAt) {
        this.userId = userId;
        this.amountMl = amountMl;
        this.loggedAt = loggedAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getAmountMl() {
        return amountMl;
    }

    public void setAmountMl(int amountMl) {
        this.amountMl = amountMl;
    }

    public @NonNull Instant getLoggedAt() {
        return loggedAt;
    }

    public void setLoggedAt(@NonNull Instant loggedAt) {
        this.loggedAt = loggedAt;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }
}
